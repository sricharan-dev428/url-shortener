# URL Shortener — v0.1 spec

## What it does

User will give a URL and get back a code of 7 characters.
User can also retrieve the original URL by giving the code.
Both operations are based on user choice in the terminal.

## In scope

- Code generation for URLs (http/https).
- Retrieving URLs using the code.
- Handling unknown codes.
- Handling collisions if two different URLs get the same code.
- Handling bad inputs like empty or invalid URLs by showing a clear error without crashing.

## Out of scope (v0.1)

- No accounts, no expiry, no analytics, no website. Just the terminal for now.
- We dont check if a website is reachable.
- No permanent storage for now.

## Rules

### Input

- URL should be a valid absolute URL starting with http or https and should have a host.
- For retrieving the URL, user should enter a valid 7-character code.
- I think trimming is the best option for spaces at the beginning or end because users might accidentally copy spaces along with the URL.
- If there is a space in the middle of the URL or code, its invalid

### Output

- A 7-character code if user gives a valid URL for shortening.
- Original URL if user gives an existing code for retrieval

### Bad input

- null (comes from code or test cases, not directly from terminal)
- Empty URL
- Plain text
- Just blank spaces
- Incorrect URL format
- URLs other than http or https

Error message: Invalid URL. We only accept valid HTTP or HTTPS URLs.

### Unknown code

If the code format is valid but the code doesnt exist:

Error message: Code not found.

If the code has incorrect length or special characters:

Error message: Invalid code format.

### Same URL twice (decision + tradeoff)

There are 2 scenarios:

1. Return the same code if the URL already exists.
2. Generate another code for the same URL every time.

I would go for the 1st option because the user will get the same code every time for the same URL instead of having multiple codes.

We can use 2 HashMaps:

- Code -> URL
- URL -> Code

We can use containsKey() or get() to check if the URL already exists, which normally takes O(1) time. So we dont have to check every URL individually.

Tradeoff is that we need extra memory for maintaining another HashMap.

If we go with the 2nd option, we dont need another HashMap, but we might end up storing multiple codes for the same URL.

So the 1st option doesnt necessarily save memory, but its more consistent for the user.

### Collisions (decision + reasoning)

I think the code should be unique for each different URL.

If the generated code already exists, generate a new code until an unused one is found. We should not overwrite the existing URL.

As per the collision risk:

- Uppercase letters = 26
- Lowercase letters = 26
- Numbers = 10
- Total = 62

62^7 = 3,521,614,606,208 possibilities.

Collisions are still possible but the chances are low for a small application like v0.1 assuming codes are generated uniformly at random

### Code format

- Exactly 7 characters.
- Mix of uppercase, lowercase letters and numbers are allowed.
- No special characters or spaces.
- Codes are case-sensitive.
- aZ3k9Q1 and az3k9q1 are treated as different codes.

### Persistence

Links dont survive the restart in this version.

Everything is stored in memory and will be lost once the application is closed.

## Examples

### Terminal menu

    1. Shorten URL
    2. Retrieve URL
    3. Exit

    Enter choice:

### Example 1: Valid URL

    Enter choice: 1
    Enter URL: https://google.com
    Short code: aZ3k9Q1

### Example 2: Retrieving URL

    Enter choice: 2
    Enter code: aZ3k9Q1
    Original URL: https://google.com

### Example 3: Invalid URL

    Enter choice: 1
    Enter URL: hello
    Error: Invalid URL. We only accept valid HTTP or HTTPS URLs.

### Example 4: Invalid or unknown code

    Enter choice: 2
    Enter code: hello
    Error: Invalid code format.

    Enter choice: 2
    Enter code: xY9k2B7
    Error: Code not found.

### Invalid menu choice

If user enters anything other than 1, 2 or 3, show an error message and display the menu again. The application should not crash.

Error message: Invalid choice. Please enter 1, 2 or 3.

### URL equality

URLs are compared as exact strings after trimming.

For example, https://google.com and https://google.com/ are treated as different URLs and will get different codes.

No URL normalization in v0.1.