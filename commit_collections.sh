#!/bin/bash

# Start and end dates
start_date="2023-06-10"
end_date="2023-08-20"

# Random commit messages
messages=(
    "Practiced Java collection class"
    "Improved data structure code"
    "Added collection example"
    "Updated collection examples"
    "Worked on Java Collections"
    "Refactored collection code"
)

current_date="$start_date"

while [ "$(date -d "$current_date" +%Y-%m-%d)" != "$(date -d "$end_date + 1 day" +%Y-%m-%d)" ]; do

    # Skip weekends
    day_of_week=$(date -d "$current_date" +%u)
    if [[ $day_of_week -lt 6 ]]; then
        # Pick a random commit message
        rand_index=$((RANDOM % ${#messages[@]}))
        commit_msg="${messages[$rand_index]} ($current_date)"

        # Add all Java files in collectionFramework folder
        git add src/collectionFramework/*.java

        # Commit with past date
        GIT_COMMITTER_DATE="$current_date 12:00:00" \
        git commit --date="$current_date 12:00:00" -m "$commit_msg"
    fi

    # Move to next day
    current_date=$(date -d "$current_date + 1 day" +%Y-%m-%d)
done
