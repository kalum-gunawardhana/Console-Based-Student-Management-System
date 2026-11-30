from dataclasses import dataclass

@dataclass
class Student:
    student_id: str
    name: str
    grade: float


class StudentManagementSystem:

    def __init__(self):
        self.students = [
            Student("AZ001", "Amara Silva", 78.0),
            Student("AZ002", "Nimal Perera", 64.5),
            Student("AZ003", "Ishara Fernando", 89.0),
        ]

    def add_student(self, student_id, name, grade):
        if any(student.student_id.casefold() == student_id.casefold()
               for student in self.students):
            raise ValueError("That student ID already exists.")
        if not 0 <= grade <= 100:
            raise ValueError("Grade must be between 0 and 100.")
        if not name.strip():
            raise ValueError("Student name cannot be empty.")
        self.students.append(Student(student_id.strip(), name.strip(), grade))

    def search_student(self, student_id):
        for student in self.students:
            if student.student_id.casefold() == student_id.strip().casefold():
                return student
        return None

    def display_students(self):
        if not self.students:
            print("No student records are available.")
            return
        print("\nSTUDENT RECORDS")
        print("-" * 55)
        print(f"{'ID':<12}{'NAME':<28}{'GRADE':>8}")
        print("-" * 55)
        for student in self.students:
            print(f"{student.student_id:<12}{student.name:<28}"
                  f"{student.grade:>8.1f}")

    def calculate_average(self):
        if not self.students:
            return None
        total = 0.0
        for student in self.students:
            total += student.grade
        return total / len(self.students)

    def sort_by_grade(self):
        records = self.students
        n = len(records)
        for pass_number in range(n - 1):
            swapped = False
            for index in range(n - pass_number - 1):
                if records[index].grade < records[index + 1].grade:
                    records[index], records[index + 1] = (
                        records[index + 1], records[index]
                    )
                    swapped = True
            if not swapped:
                break

    def remove_student(self, student_id):
        student = self.search_student(student_id)
        if student is None:
            return False
        self.students.remove(student)
        return True


def read_grade():
    while True:
        try:
            grade = float(input("Enter grade (0-100): "))
            if 0 <= grade <= 100:
                return grade
            print("Grade must be between 0 and 100.")
        except ValueError:
            print("Please enter a valid number.")


def show_menu():
    print("\nASTRAZENECA CAMPUS - STUDENT MANAGEMENT")
    print("1. Add student")
    print("2. Display all students")
    print("3. Search for a student")
    print("4. Calculate average grade")
    print("5. Sort students by grade (highest first)")
    print("6. Remove a student")
    print("0. Exit")
    return input("Select an option: ").strip()


def handle_menu_event(system, choice):
    if choice == "1":
        student_id = input("Enter student ID: ").strip()
        name = input("Enter student name: ").strip()
        grade = read_grade()
        try:
            system.add_student(student_id, name, grade)
            print("Student added successfully.")
        except ValueError as error:
            print(f"Could not add student: {error}")
    elif choice == "2":
        system.display_students()
    elif choice == "3":
        student_id = input("Enter student ID to search: ")
        student = system.search_student(student_id)
        if student:
            print(f"Found: {student.student_id} | {student.name} | "
                  f"{student.grade:.1f}")
        else:
            print("Student not found.")
    elif choice == "4":
        average = system.calculate_average()
        if average is None:
            print("There are no grades to average.")
        else:
            print(f"Average grade: {average:.2f}")
    elif choice == "5":
        system.sort_by_grade()
        print("Records sorted by grade, highest first.")
        system.display_students()
    elif choice == "6":
        student_id = input("Enter student ID to remove: ")
        if system.remove_student(student_id):
            print("Student removed.")
        else:
            print("Student not found.")
    elif choice == "0":
        print("Exiting Student Management System.")
    else:
        print("Invalid menu option. Choose 0-6.")


def main():
    system = StudentManagementSystem()
    while True:
        choice = show_menu()
        handle_menu_event(system, choice)
        if choice == "0":
            break


if __name__ == "__main__":
    main()
