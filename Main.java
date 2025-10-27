import java.util.*;
import java.util.function.*;
import java.util.stream.*;

// Вспомогательные классы
class HeavyBox {
    private double weight;

    public HeavyBox(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "HeavyBox{weight=" + weight + "}";
    }
}

class Phone {
    private String number;
    private String type; // "MOBILE" или "STATIONARY"

    public Phone(String number, String type) {
        this.number = number;
        this.type = type;
    }

    public String getNumber() { return number; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return "Phone{number='" + number + "', type='" + type + "'}";
    }
}

class Client {
    private int id;
    private String name;
    private int age;
    private List<Phone> phones;

    public Client(int id, String name, int age, List<Phone> phones) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phones = phones;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public List<Phone> getPhones() { return phones; }

    @Override
    public String toString() {
        return "Client{id=" + id + ", name='" + name + "', age=" + age +
                ", phones=" + phones + "}";
    }
}

class Student {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private int birthYear;
    private String address;
    private String phone;
    private String faculty;
    private int course;
    private String group;

    // Конструктор по умолчанию
    public Student() {}

    // Конструктор с основными параметрами
    public Student(int id, String lastName, String firstName, String faculty, int course) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.faculty = faculty;
        this.course = course;
    }

    // Полный конструктор
    public Student(int id, String lastName, String firstName, String middleName,
                   int birthYear, String address, String phone, String faculty,
                   int course, String group) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthYear = birthYear;
        this.address = address;
        this.phone = phone;
        this.faculty = faculty;
        this.course = course;
        this.group = group;
    }

    // Геттеры
    public int getId() { return id; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public int getBirthYear() { return birthYear; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getFaculty() { return faculty; }
    public int getCourse() { return course; }
    public String getGroup() { return group; }

    // Сеттеры
    public void setId(int id) { this.id = id; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public void setBirthYear(int birthYear) { this.birthYear = birthYear; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setFaculty(String faculty) { this.faculty = faculty; }
    public void setCourse(int course) { this.course = course; }
    public void setGroup(String group) { this.group = group; }

    @Override
    public String toString() {
        return String.format(
                "Student{id=%d, name='%s %s %s', birthYear=%d, faculty='%s', course=%d, group='%s'}",
                id, lastName, firstName, middleName, birthYear, faculty, course, group
        );
    }
}

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Задание 1: Проверка пустой строки");
        task1();

        System.out.println("\nЗадание 2: Проверка строки на начало и конец");
        task2();

        System.out.println("\nЗадание 3: Обработка HeavyBox");
        task3();

        System.out.println("\nЗадание 4: Проверка числа");
        task4();

        System.out.println("\nЗадание 5: Случайное число");
        task5();

        System.out.println("\nЗадание 6: Stream API операции");
        task6();

        System.out.println("\nЗадание 7: Поиск самого молодого клиента");
        task7();

        System.out.println("\nЗадание 8: Работа со студентами");
        task8();

        scanner.close();
    }

    // Задание 1
    public static void task1() {
        System.out.print("Введите строку для проверки: ");
        String input = scanner.nextLine();

        // a. Проверка что строка не null
        Predicate<String> isNotNull = str -> str != null;
        System.out.println("isNotNull.test(input): " + isNotNull.test(input));

        // b. Проверка что строка не пуста
        Predicate<String> isNotEmpty = str -> str != null && !str.isEmpty();
        System.out.println("isNotEmpty.test(input): " + isNotEmpty.test(input));

        // c. Комбинированная проверка
        Predicate<String> isNotNullAndNotEmpty = isNotNull.and(str -> !str.isEmpty());
        System.out.println("isNotNullAndNotEmpty.test(input): " + isNotNullAndNotEmpty.test(input));
    }

    // Задание 2
    public static void task2() {
        System.out.print("Введите строку для проверки (начинается с J/N и заканчивается на A): ");
        String input = scanner.nextLine();

        Predicate<String> startsWithJorN = str -> str != null &&
                (str.startsWith("J") || str.startsWith("N") || str.startsWith("j") || str.startsWith("n"));
        Predicate<String> endsWithA = str -> str != null && (str.endsWith("A") || str.endsWith("a"));

        Predicate<String> combined = startsWithJorN.and(endsWithA);

        System.out.println("Результат проверки: " + combined.test(input));
    }

    // Задание 3
    public static void task3() {
        System.out.print("Введите вес ящика: ");
        double weight = scanner.nextDouble();
        scanner.nextLine(); // очистка буфера

        HeavyBox box = new HeavyBox(weight);

        Consumer<HeavyBox> shipBox = boxObj ->
                System.out.println("Отправляем ящик с весом " + boxObj.getWeight());
        Consumer<HeavyBox> deliverBox = boxObj ->
                System.out.println("Отгрузили ящик с весом " + boxObj.getWeight());

        Consumer<HeavyBox> combined = shipBox.andThen(deliverBox);

        combined.accept(box);
    }

    // Задание 4
    public static void task4() {
        System.out.print("Введите число для проверки: ");
        int number = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        Function<Integer, String> checkNumber = num -> {
            if (num > 0) return "Положительное число";
            else if (num < 0) return "Отрицательное число";
            else return "Ноль";
        };

        System.out.println(number + ": " + checkNumber.apply(number));
    }

    // Задание 5
    public static void task5() {
        System.out.print("Сколько случайных чисел сгенерировать? ");
        int count = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        Supplier<Integer> randomSupplier = () -> (int)(Math.random() * 11);

        System.out.println("Случайные числа от 0 до 10:");
        for (int i = 0; i < count; i++) {
            System.out.print(randomSupplier.get() + " ");
        }
        System.out.println();
    }

    // Задание 6
    public static void task6() {
        // a. Среднее значение списка целых чисел
        System.out.print("Введите числа через пробел для вычисления среднего: ");
        String numbersInput = scanner.nextLine();
        List<Integer> numbers = Arrays.stream(numbersInput.split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        double average = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println("a. Среднее значение: " + average);

        // b. Строки в верхний регистр с префиксом
        System.out.print("Введите строки через запятую: ");
        String stringsInput = scanner.nextLine();
        List<String> strings = Arrays.stream(stringsInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        List<String> transformedStrings = strings.stream()
                .map(str -> "new" + str.toUpperCase())
                .collect(Collectors.toList());
        System.out.println("b. Преобразованные строки: " + transformedStrings);

        // c. Квадраты уникальных элементов
        System.out.print("Введите числа через пробел для поиска уникальных: ");
        String uniqueInput = scanner.nextLine();
        List<Integer> numbersWithDuplicates = Arrays.stream(uniqueInput.split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        List<Integer> uniqueSquares = numbersWithDuplicates.stream()
                .filter(n -> Collections.frequency(numbersWithDuplicates, n) == 1)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("c. Квадраты уникальных элементов: " + uniqueSquares);

        // d. Строки начинающиеся с заданной буквы, отсортированные
        System.out.print("Введите букву для фильтрации строк: ");
        char startLetter = scanner.nextLine().charAt(0);

        List<String> filteredWords = strings.stream()
                .filter(word -> !word.isEmpty() && Character.toLowerCase(word.charAt(0)) == Character.toLowerCase(startLetter))
                .sorted()
                .collect(Collectors.toList());
        System.out.println("d. Строки на '" + startLetter + "': " + filteredWords);

        // e. Последний элемент коллекции или исключение
        try {
            String lastElement = strings.stream()
                    .reduce((first, second) -> second)
                    .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"));
            System.out.println("e. Последний элемент: " + lastElement);
        } catch (NoSuchElementException e) {
            System.out.println("e. Ошибка: " + e.getMessage());
        }

        // f. Сумма чётных чисел в массиве
        System.out.print("Введите числа через пробел для суммы чётных: ");
        String evenInput = scanner.nextLine();
        int[] array = Arrays.stream(evenInput.split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int sumEven = Arrays.stream(array)
                .filter(n -> n % 2 == 0)
                .sum();
        System.out.println("f. Сумма чётных чисел: " + sumEven);

        // g. Преобразование строк в Map
        Map<Character, String> charMap = strings.stream()
                .filter(str -> !str.isEmpty())
                .collect(Collectors.toMap(
                        str -> str.charAt(0),
                        str -> str.length() > 1 ? str.substring(1) : "",
                        (existing, replacement) -> existing + "," + replacement
                ));
        System.out.println("g. Map из строк: " + charMap);
    }

    // Задание 7
    public static void task7() {
        System.out.print("Сколько клиентов хотите создать? ");
        int clientCount = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        List<Client> clients = new ArrayList<>();

        for (int i = 0; i < clientCount; i++) {
            System.out.println("\n--- Клиент " + (i + 1) + " ---");
            System.out.print("Введите ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Введите имя: ");
            String name = scanner.nextLine();

            System.out.print("Введите возраст: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Сколько телефонов у клиента? ");
            int phoneCount = scanner.nextInt();
            scanner.nextLine();

            List<Phone> phones = new ArrayList<>();
            for (int j = 0; j < phoneCount; j++) {
                System.out.println("Телефон " + (j + 1) + ":");
                System.out.print("Номер: ");
                String number = scanner.nextLine();

                System.out.print("Тип (MOBILE/STATIONARY): ");
                String type = scanner.nextLine().toUpperCase();

                phones.add(new Phone(number, type));
            }

            clients.add(new Client(id, name, age, phones));
        }

        System.out.println("\nВсе клиенты:");
        clients.forEach(System.out::println);

        // Находим самого молодого клиента с мобильным телефоном
        Optional<Client> youngestClient = clients.stream()
                .filter(client -> client.getPhones().stream()
                        .anyMatch(phone -> "MOBILE".equals(phone.getType())))
                .min(Comparator.comparingInt(Client::getAge));

        if (youngestClient.isPresent()) {
            System.out.println("\nСамый молодой клиент с мобильным телефоном: " + youngestClient.get());
        } else {
            System.out.println("\nКлиентов с мобильными телефонами не найдено");
        }
    }

    // Задание 8
    public static void task8() {
        System.out.print("Сколько студентов хотите создать? ");
        int studentCount = scanner.nextInt();
        scanner.nextLine();

        List<Student> studentsList = new ArrayList<>();

        for (int i = 0; i < studentCount; i++) {
            System.out.println("\n--- Студент " + (i + 1) + " ---");
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Фамилия: ");
            String lastName = scanner.nextLine();

            System.out.print("Имя: ");
            String firstName = scanner.nextLine();

            System.out.print("Отчество: ");
            String middleName = scanner.nextLine();

            System.out.print("Год рождения: ");
            int birthYear = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Адрес: ");
            String address = scanner.nextLine();

            System.out.print("Телефон: ");
            String phone = scanner.nextLine();

            System.out.print("Факультет: ");
            String faculty = scanner.nextLine();

            System.out.print("Курс: ");
            int course = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Группа: ");
            String group = scanner.nextLine();

            Student student = new Student(id, lastName, firstName, middleName, birthYear,
                    address, phone, faculty, course, group);
            studentsList.add(student);
        }

        Student[] students = studentsList.toArray(new Student[0]);

        System.out.println("\nВсе студенты:");
        for (Student student : students) {
            System.out.println(student);
        }

        // a. Список студентов заданного факультета
        System.out.print("\nВведите факультет для поиска: ");
        String targetFaculty = scanner.nextLine();

        System.out.println("\na. Список студентов факультета '" + targetFaculty + "':");

        // Способ 1: циклы и операторы условия
        System.out.println("Способ 1 (циклы):");
        for (Student student : students) {
            if (targetFaculty.equalsIgnoreCase(student.getFaculty())) {
                System.out.println(student);
            }
        }

        // Способ 2: методы коллекций
        System.out.println("\nСпособ 2 (методы коллекций):");
        List<Student> facultyStudents = new ArrayList<>();
        for (Student student : studentsList) {
            if (targetFaculty.equalsIgnoreCase(student.getFaculty())) {
                facultyStudents.add(student);
            }
        }
        facultyStudents.forEach(System.out::println);

        // Способ 3: Stream API
        System.out.println("\nСпособ 3 (Stream API):");
        Arrays.stream(students)
                .filter(student -> targetFaculty.equalsIgnoreCase(student.getFaculty()))
                .forEach(System.out::println);

        // b. Списки студентов для каждого факультета и курса
        System.out.println("\nb. Списки студентов по факультетам и курсам:");
        Map<String, Map<Integer, List<Student>>> byFacultyAndCourse = Arrays.stream(students)
                .collect(Collectors.groupingBy(
                        Student::getFaculty,
                        Collectors.groupingBy(Student::getCourse)
                ));

        byFacultyAndCourse.forEach((faculty, courses) -> {
            System.out.println("Факультет: " + faculty);
            courses.forEach((course, courseStudents) -> {
                System.out.println("  Курс " + course + ":");
                courseStudents.forEach(student ->
                        System.out.println("    - " + student.getLastName() + " " + student.getFirstName()));
            });
        });

        // c. Список студентов, родившихся после заданного года
        System.out.print("\nВведите год для фильтрации студентов: ");
        int targetYear = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        System.out.println("\nc. Список студентов, родившихся после " + targetYear + " года:");

        // Способ 1: циклы
        System.out.println("Способ 1 (циклы):");
        for (Student student : students) {
            if (student.getBirthYear() > targetYear) {
                System.out.println(student);
            }
        }

        // Способ 2: методы коллекций
        System.out.println("\nСпособ 2 (методы коллекций):");
        List<Student> youngStudents = new ArrayList<>();
        for (Student student : studentsList) {
            if (student.getBirthYear() > targetYear) {
                youngStudents.add(student);
            }
        }
        youngStudents.forEach(System.out::println);

        // Способ 3: Stream API
        System.out.println("\nСпособ 3 (Stream API):");
        Arrays.stream(students)
                .filter(student -> student.getBirthYear() > targetYear)
                .forEach(System.out::println);
    }
}