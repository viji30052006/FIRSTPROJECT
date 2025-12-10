# FIRSTPROJECT
The Email class is designed to create and manage professional email accounts for employees in a company. It provides functionalities for automated email generation, password creation, mailbox management, and alternate email configuration. This system simulates a basic corporate email setup, useful for HR onboarding, training, or educational purposes.

Key Features

*  Automatic Email Generation:
*  Combines employee first name, last name, department, and company domain to create a professional email.
*  Example: viji.gayu@dev.company.com.

Department Selection:

 *  Users select their department using numeric codes (Sales, Development, Accounting, or None).
 *  Department affects the email domain prefix.

Password Generation:

 *  Generates a random secure password including uppercase letters, numbers, and symbols.
 *  Password length is customizable.

Mailbox Management:

 *  Default mailbox capacity is 500MB, with the option to increase it.

Alternate Email Support:

 *  Users can set a personal alternate email for recovery or forwarding.

Password Update:

 *  Users can change their email password anytime.

Information Display:

 * Provides a summary of the employee’s name, email, mailbox capacity, and alternate email.

Technical Aspects:

  *  Object-Oriented Design: Uses encapsulation, constructors, and methods.
  *  Modern Java Features: Implements switch expressions for department selection.
  *  Randomization: Generates secure passwords using a random character set.
  *  User Interaction: Handles input via the Scanner class.

Future Enhancements:

  *  Integrate with databases to manage multiple users.
  *  Add GUI or web interface for easier use.
  *  Improve password security using SecureRandom.
  *  Include input validation and email format verification.
