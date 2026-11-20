public class Person {

        String firstName, lastName, gender;
        int age;
        double weight, height;
        String ethnicGroup, religion;

        public Person(String firstName,String lastName, int age) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
        }

    public String getOccupation() {
        return "";   // a plain person has no special role
    }

        public int getAge() {
            return age;
        }

        public double getHeight() {
            return height;
        }

        public double getWeight() {
            return weight;
        }

        public String getLastName() {
            return lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getEthnicGroup() {
            return ethnicGroup;
        }

        public String getGender() {
            return gender;
        }

        public String getReligion() {
            return religion;
        }

        public void greeting() {
            System.out.println("Hello! My name is " + getFirstName() + " " + getLastName() + ". Nice to meet you!");
        }
        public void prayer() {
            System.out.println("God we pray for those around us and that you watch over them today.");
        }
        public void nap() {
            System.out.println("I'm going to take a nap. Be back in a bit!");
        }

        public void eat() {
            System.out.println("I'm hungry.. I'll be right back going to eat something.");
        }

        public void setReligion(String religion) {
            this.religion = religion;
        }

}
