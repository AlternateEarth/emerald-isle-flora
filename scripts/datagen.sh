#!/usr/bin/env bash
#
# Regenerates every checked-in datagen output in one go, the same way CI's verify-datagen
# step checks it (see docs/CONTRIBUTING.md, "Adding/changing natural worldgen" and
# "Adding/changing recipes"):
#
#   1. Runs datagen once per generated tree, one Fabric target at a time (never in parallel:
#      two runs into the same tree race on Fabric's stale-file cache and can delete files):
#        :1.20.1-fabric -> src/main/generated/yarn
#        :26.2-fabric   -> src/main/generated/mojmap
#        :26.3-fabric   -> src/main/generated/mojmap-26.3-plus
#      Each tree (and its gitignored .cache) is cleared first, so the run writes everything
#      fresh and anything no longer generated disappears, as it would in CI's clean checkout.
#   2. Moves the recipe/advancement output out of each tree into its versions/data format
#      group (1.20.1, 1.21.11-plus, 26.3-plus), keeping the hand-written yew_shelf.json.
#   3. Shows what changed, so you can review and commit it.
#
# Usage, from anywhere in the repo (Gradle must run on JDK 25, see README.md):
#   scripts/datagen.sh

set -euo pipefail

cd "$(dirname "$0")/.."

DATA=data/emeraldisleflora

# regen <fabric target> <generated tree> <versions/data group> <recipe dir> <advancement dir>
regen() {
    local target=$1 tree=src/main/generated/$2 group=versions/data/$3/src/main/resources/$DATA
    local recipes=$4 advancements=$5

    echo "==> $target -> $tree"
    rm -rf "$tree"
    ./gradlew ":$target:runDatagen"

    for dir in "$recipes" "$advancements"; do
        if [ ! -d "$tree/$DATA/$dir" ]; then
            echo "error: $target wrote no $dir output to $tree/$DATA/$dir" >&2
            exit 1
        fi
        mkdir -p "$group/$dir"
        # Replace the group's generated files, but keep the hand-written yew shelf.
        find "$group/$dir" -type f ! -name yew_shelf.json -delete
        cp -r "$tree/$DATA/$dir/." "$group/$dir/"
        rm -rf "${tree:?}/$DATA/$dir"
    done
}

regen 1.20.1-fabric yarn              1.20.1       recipes advancements
regen 26.2-fabric   mojmap            1.21.11-plus recipe  advancement
regen 26.3-fabric   mojmap-26.3-plus  26.3-plus    recipe  advancement

echo
echo "==> Changes to generated data (review, then commit them with your code):"
git status --short -- src/main/generated versions/data
