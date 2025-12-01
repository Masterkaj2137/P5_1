public class Student {

  private String Name;
  private int Age;
  private String BirthDate;

  public Student(String name, int age) {
    Name = name;
    Age = age;
    BirthDate = "Unknown";
  }

  public Student(String name, int age, String birthDate) {
    Name = name;
    Age = age;
    BirthDate = birthDate;
  }

  public String GetName() { return Name; }
  public int GetAge() { return Age; }
  public String GetBirthDate() { return BirthDate; }

  public String ToString() {
    return Name + " " + Age + " " + BirthDate;
  }

    public static Student Parse(String str) {
        String[] data = str.split(" ");

        // Student, który został zapisany z 3 polami (Imię Wiek Unknown)
        if(data.length == 3 && data[2].equals("Unknown")) {
            try {
                return new Student(data[0], Integer.parseInt(data[1]));
            } catch (NumberFormatException e) {
                 return new Student("ParseError", -1, "Unknown");
            }
        }

        if(data.length >= 3) {
            String name = data[0];
            int age;
            try {
                age = Integer.parseInt(data[1]);
            } catch (NumberFormatException e) {
                 return new Student("ParseError", -1, "Unknown");
            }

            StringBuilder birthDateBuilder = new StringBuilder();
            for(int i = 2; i < data.length; i++) {
                birthDateBuilder.append(data[i]);
                if(i < data.length - 1) birthDateBuilder.append(" ");
            }

            return new Student(name, age, birthDateBuilder.toString());
        }

        return new Student("ParseError", -1, "Unknown");
      }
  }

