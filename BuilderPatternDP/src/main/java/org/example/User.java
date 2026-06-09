package org.example;

public class User {
    private final String name;
    private final int age;
    private final String address;
    private final String contactInfo;

    private User(String name, int age, String address, String contactInfo) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.contactInfo = contactInfo;
    }

    static class UserBuilder{
        private String name;
        private int age;
        private String address;
        private String contactInfo;

        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public UserBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

        public UserBuilder setContactInfo(String contactInfo) {
            this.contactInfo = contactInfo;
            return this;
        }

        public User build(){
            return new User(name,age,address,contactInfo);
        }
    }
}
