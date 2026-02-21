## 📌 About This Project

This project solves a polynomial reconstruction problem using Java.

We are given multiple roots of a polynomial in JSON format.  
Each root contains:
- x value (the key)
- y value (given in a specific number base)

We are also given:
- n → total number of roots
- k → minimum number of roots required

Since k = m + 1, we can reconstruct a polynomial of degree m.

The goal is to find **f(0)**, which is the constant term of the polynomial (also called the secret).

---

## 🧠 How I Solved It

1. Read the JSON file.
2. Extract n and k values.
3. Convert y values from their given base to decimal using BigInteger.
4. Store the first k points.
5. Apply Lagrange Interpolation formula.
6. Calculate and print f(0).

---

## 💻 Language Used

- Java
- BigInteger (to handle large numbers)
