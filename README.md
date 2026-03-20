ATM Project – Milestone 1
Overview

This version of the project completes Milestone 1 requirements by implementing a basic account system with a menu. The program allows a user to interact with a checking account through simple banking operations.

Program Structure (High-Level Logic)

Create an interface called HasMenu
define method menu() → returns user choice
define method start() → controls program loop

Create a class called CheckingAccount that implements HasMenu

declare variable:
    balance (double)

create scanner for user input  
Menu System Logic

menu():
display:
0) quit
1) check balance
2) deposit
3) withdraw
prompt user for input
return input as string

Main Program Loop

start():
loop forever:
get user choice from menu
convert input to integer

    if choice == 1:
        call checkBalance()

    if choice == 2:
        call makeDeposit()

    if choice == 3:
        call makeWithdrawal()

    if choice == 0:
        exit loop

    otherwise:
        display "invalid choice"
Account Operations

checkBalance():
display "Checking balance..."
display formatted balance

makeDeposit():
display "Making a deposit..."
ask user for amount
read double safely
add amount to balance
display new balance

makeWithdrawal():
display "Making a withdrawal..."
ask user for amount
read double safely
subtract amount from balance
display new balance

Input Handling

getDouble():
try to read input as double
if input is invalid:
return 0

Program Execution

main():
create CheckingAccount object
call start()

Key Concepts Used

Interface:
HasMenu ensures all menu-based classes follow same structure

Loop:
program continues running until user exits

Encapsulation:
balance is private and only modified through methods

Error Handling:
prevents crashes from invalid user input
