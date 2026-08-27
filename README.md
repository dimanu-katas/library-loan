# :books: Library Loan Kata :books:

## Resources

These instructions where extracted from Crafting Software substack profile. You can find the original instructions in the link below.

[![Web](https://img.shields.io/badge/Crafting_Software-Library_Loan_Kata-14a1f0?style=for-the-badge&logo=web&logoColor=white&labelColor=101010)](https://emmanuelvalverderamos.substack.com/p/kata-2-library-loan)

## Description

A small library lends books to members.
Members can borrow available books up to a fixed limit. A book already borrowed cannot be borrowed by other member, but 
this member can reserve it and wait till it's returned.
The kata consists on building the behavior needed to borrow, return, and reserve books safely.

### Vocabulary

This is the vocabulary the business uses, it's not a model proposal:
- Library
- Book
- Member
- Borrowed book
- Available book
- Waiting member
- Reservation
- Loan limit
- Borrowing request
- Return request
- Reservation request
- Rejected request 

### Rules

A member should be able to:
- Borrow an available book
- See their borrowed books
- Return a book they borrowed
- Reserve a book borrowed by another member
- Borrow a returned book that was reserved for them

There are some restrictions:
- A member can only borrow at most 3 books
- A book can be borrowed by one member at a time
- A member cannot reserve a book they already borrowed
- An available book cannot be reserved
- A returned reserved book is available only to the waiting member
- A rejected operation must not change the previous valid state

## Objective

This kata can be used to train a lot of aspects of Software Development.

The main goal of the kata is to model behavior, business conditions, aftereffects, and building a solution
that speaks the same language as the users. You can use it to
- Practice design operations as contracts: what must be true before an operation, what happens
when it successes or fails
- Practice Outside-In TDD
- Practice Domain Driven Design and behavior-rich domains

## Visit my GitHub profile to see all solved katas 🚀

[![Web](https://img.shields.io/badge/GitHub-Dimanu.py-14a1f0?style=for-the-badge&logo=github&logoColor=white&labelColor=101010)](https://github.com/orgs/dimanu-katas/repositories)