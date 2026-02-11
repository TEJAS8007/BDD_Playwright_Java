Feature:performing data test
Scenario Outline:Passing multiple login data
Given user should naviagate to "https://www.saucedemo.com/"
When user should send '<username>' and '<password>'
Then click on login button

Examples:
           |     username           |     password   |
           |standard_user           |   secret_sauce |
           |locked_out_user         |   secret_sauce |
           |problem_user            |   secret_sauce |
           |performance_glitch_user |   secret_sauce |
           |error_user              |   secret_sauce |
           |visual_user             |   secret_sauce |