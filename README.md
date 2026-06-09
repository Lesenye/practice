# practice

1. #suggestion
kotlinButton(
    onClick = {
        results = when (text) {
            "Morning" -> "Send good morning text"
            "Midday" -> "Go to the mall"
            "Afternoon" -> "Take a friend out for lunch"
            "Evening" -> "Call a family member to check on them"
            "Night" -> "Send a goodnight text"
            else -> "Invalid input"
        }
    }
) {
    Text("Get Suggestion") // Button label
}

// This displays the result below the button
Text(text = results)
The key parts are:
The onClick lambda — this runs when the button is pressed. It uses a when expression (Kotlin's version of switch/case) to check what the user typed and assigns the matching suggestion to results.
Text(text = results) — this displays whatever is stored in results. Since results is a remember { mutableStateOf("") } variable, Jetpack Compose automatically re-renders the Text whenever its value changes.
So the full flow is:

User types e.g. "Morning" in the text field
User clicks the button
onClick fires → results gets set to "Send good morning text"
Compose detects the state change → re-draws the Text with the new result

Make sure your Text(text = results) line is placed after the Button inside your Column, otherwise the result won't show up on screen.

----------------------------------------------------------------------------------------------------------------------------------------------------------------
2 searching nav

In your HomeFragment.kt or HomeActivity.kt:
kotlinbinding.searchButton.setOnClickListener {
    val searchText = binding.searchEditText.text.toString().trim().lowercase()

    when (searchText) {
        "profile" -> navigateToProfile()
        "settings" -> navigateToSettings()
        "about" -> navigateToAbout()
        else -> binding.errorText.text = "Page \"$searchText\" not found"
    }
}

If you are using Fragments with Navigation Component:
kotlinprivate fun navigateToProfile() {
    findNavController().navigate(R.id.action_homeFragment_to_profileFragment)
}

private fun navigateToSettings() {
    findNavController().navigate(R.id.action_homeFragment_to_settingsFragment)
}

private fun navigateToAbout() {
    findNavController().navigate(R.id.action_homeFragment_to_aboutFragment)
}

If you are using separate Activities:
kotlinprivate fun navigateToProfile() {
    val intent = Intent(this, ProfileActivity::class.java)
    startActivity(intent)
}

private fun navigateToSettings() {
    val intent = Intent(this, SettingsActivity::class.java)
    startActivity(intent)
}

private fun navigateToAbout() {
    val intent = Intent(this, AboutActivity::class.java)
    startActivity(intent)
}
------------------------------------------------------------------------------------------------------------------------------------------------------------------
3.space + text field
  Spacer(modifier = Modifier.height(20.dp))
                    var DisplayList by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = DisplayList,
                        onValueChange = { DisplayList = it },
                        label = { Text("Display List") },
                        placeholder = { Text("Display List") }
                    )

-----------------------------------------------------------------------------------------------------------------------------------------------------------------









