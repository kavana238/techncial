class Car:
    def __init__(self, make, model, year):
        self.make = make
        self.model = model
        self.year = year
    

    def display_info(self):
        print(f"Car Make: {self.make}, Model: {self.model}, Year: {self.year}")

    def start_engine(self):
        print(f"The engine of {self.make} {self.model} is now running.")

car1 = Car("Toyota", "Camry", 2020)
car1.display_info()
car1.start_engine()

car2 = Car("Honda", "Civic", 2019)
car2.display_info()
car2.start_engine()

car3 = Car("Ford", "Mustang", 2021)
car3.display_info()
car3.start_engine()