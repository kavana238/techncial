def classes(a, b):
    if a > b:
        return "Class A is greater"
    elif a < b:
        return "Class B is greater"
    else:
        return "Both classes are equal"

# Taking input and converting to int
a = int(input("Enter value for Class A: "))
b = int(input("Enter value for Class B: "))

# Printing the result
print(classes(a, b))


