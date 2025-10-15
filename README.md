# Unit 2 - Store Management Project

## Introduction

You are opening a new business in your community! Businesses often need programs to manage the products and services they offer and track orders and requests from customers. Your goal is to create a store management system for your business.

## Requirements

Use your knowledge of object-oriented programming and class structure and design to create your store management system:
- **Create a class hierarchy** – Develop a superclass that represents a product or service your business offers and one or more subclasses that extend the superclass to represent more specific types of products or services.
- **Declare instance variables** – Declare instance variables in the superclass that are shared with the subclasses and instance variables in the subclasses that are not shared with the superclass.
- **Write constructors** – Write no-argument and parameterized constructors in the superclass and subclasses. Subclass constructors use the super keyword to call the superclass constructor.
- **Implement accessor and mutator methods** – Write accessor and mutator methods for instance variables that should be accessible and/or modifiable from outside of the class.
- **Implement a toString() method** – Write toString() methods in the superclass and subclasses that return information about the state of an object.

## UML Diagram

Put and image of your UML Diagram here. Upload the image of your UML Diagram to your repository, then use the Markdown syntax to insert your image here.

![UML Diagram for my project](<Shoe Store UML Class Diagram.png>))

## Description

For my project, I created a **Shoe Store** program that uses **object-oriented programming** concepts such as **inheritance**, **encapsulation**, and **method overriding**. The **superclass** Shoe represents general shoe attributes like brand, price, and size, while the **subclasses** Sneaker and Sandal extend it with unique features like laces or straps. Each class includes **constructors**, **accessor** and **mutator methods**, and a custom **toString()** method to display shoe details. The **tester class**, ShoeStoreRunner, creates and prints different shoe objects to show how subclasses inherit and modify the behavior of the superclass. I chose a shoe store because it clearly demonstrates how inheritance can organize related products in a simple and realistic way.
