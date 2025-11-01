# Task: Prevent crash when loading user profile

## Source Repository
Based on Thunderbird Android open-source project (formerly K-9 Mail)  
URL: https://github.com/thunderbird/thunderbird-android  
Commit SHA: d9fdbef36cba08e58bab8828cab0448cf0a1e480

## Problem
When the user opens the Profile screen, the app may crash because the user object returned from the repository can be null.

### Expected Behavior
The app should display "Guest" instead of crashing when user data is unavailable.

### Root Cause
The ViewModel did not handle null user objects properly.

## Solution
Updated the ViewModel to safely handle null values using Kotlin's safe calls and default return operator (`?:`).

## Verification
Added a unit test to confirm that the ViewModel now returns "Guest" when the user is null.
