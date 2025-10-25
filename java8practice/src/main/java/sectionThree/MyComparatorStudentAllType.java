package sectionThree;

import java.util.Comparator;

public class MyComparatorStudentAllType  {


    static class CompareByAgeAscending implements Comparator<Student>{

        @Override
        public int compare(Student o1, Student o2) {
            return o1.getAge() > o2.getAge() ? 1 : (o1.getAge() < o2.getAge() ? -1 : 0);
        }
    }

    static class CompareByLevelAscending implements Comparator<Student>{

        @Override
        public int compare(Student o1, Student o2) {
            return o1.getLevel().compareTo(o2.getLevel()) > 0 ? 1
                    : o1.getLevel().compareTo(o2.getLevel()) < 0 ? -1
                    : 0;
        }
    }
        static class CompareByNameAscending implements Comparator<Student>{

            @Override
            public int compare(Student o1, Student o2) {
                return o1.getName().compareTo(o2.getName()) > 0 ? 1
                        : o1.getName().compareTo(o2.getName()) < 0 ? -1
                        : 0;
            }
        }


    static class CompareByAgeDescending implements Comparator<Student>{

        @Override
        public int compare(Student o1, Student o2) {
            return o1.getAge() > o2.getAge() ? -1 : (o1.getAge() < o2.getAge() ? 1 : 0);
        }
    }

    static class CompareByLevelDescending implements Comparator<Student>{

        @Override
        public int compare(Student o1, Student o2) {
            return o1.getLevel().compareTo(o2.getLevel()) > 0 ? -1
                    : o1.getLevel().compareTo(o2.getLevel()) < 0 ? 1
                    : 0;
        }
    }
    static class CompareByNameDescending implements Comparator<Student>{

        @Override
        public int compare(Student o1, Student o2) {
            return o1.getName().compareTo(o2.getName()) > 0 ? 1
                    : o1.getName().compareTo(o2.getName()) < 0 ? -1
                    : 0;
        }
    }

}
