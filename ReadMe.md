## Need
It is an android to notify the user every x minutes.
- I could not have used Alarm app, because that will be too much and also, it is not guaranteed that 
    it will repeat after x minutes (maybe 3 or 5 minutes) which the user wants.
- I could not have used Timer app, because that will notify only once and will not work repetitively.
- Also, it was not heavy functionality, so I just coded in Android Jetpack Compose.

It was a nice beginner project for Android Jetpack compose for me and got know a lot about Android lifecycle,
Jetpack compose, MVVM architecture and many more things.

## TODO
- [ ] Currently, the service is running in background even if the application is closed from the 'Recent apps'. Need to fix it.
- [ ] Proper validation checks are required for the input in text field.
    - Only 1 decimal point should be there
    - Only digits are allowed
    - If decimal point is in starting then add the 0.
    - Minimum and maximum values check also have to be added.
