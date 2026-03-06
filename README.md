# Project Manager: Deadline Countdown (JavaBasics_Task_222_V0.1)

## 📖 Description
In project management, tracking the remaining time until a milestone is critical for resource allocation. This project demonstrates how to calculate the distance between two `LocalDate` objects. By using the `ChronoUnit` utility, the application determines exactly how many days are left from the current system date to a predefined project deadline (May 15, 2027).

## 📋 Requirements Compliance
- **Current Date**: Captures `today` using `LocalDate.now()`.
- **Deadline Definition**: Sets `projectDeadline` to May 15, 2027.
- **Duration Calculation**: Implements `ChronoUnit.DAYS.between()` to find the interval.
- **Variable Mapping**: Stores the result in `daysRemaining`.

## 🚀 Architectural Stack
- Java 8+ (java.time.LocalDate, java.time.temporal.ChronoUnit)

## 🏗️ Implementation Details
The `ChronoUnit.DAYS.between(start, end)` method is part of the `java.time.temporal` package. It calculates the full number of days between two temporal objects. If the deadline is in the past relative to today, the method will return a negative value, which is useful for identifying overdue tasks.

## 📋 Expected result
```text
Today's date: 2026-03-06
Deadline date: 2027-05-15
Days remaining: 435
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Solution {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        LocalDate projectDeadline = LocalDate.of(2027, 5, 15);

        long daysRemaining = ChronoUnit.DAYS.between(today, projectDeadline);

        System.out.println("Today's date: " + today);
        System.out.println("Deadline date: " + projectDeadline);
        System.out.println("Days remaining: " + daysRemaining);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
