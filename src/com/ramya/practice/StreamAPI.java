package com.ramya.practice;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static java.time.temporal.ChronoUnit.DAYS;

public class StreamAPI {
	
	public static void main(String[] args) {
		StreamAPI streamService = new StreamAPI();
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(2);
		list.add(1);
		list.add(3);
		list.add(2);
        List<List<Integer>> newList = new ArrayList<List<Integer>>();
        ArrayList<Integer> list1=new ArrayList<Integer>();
        list1.add(10);
        list1.add(12);
        list1.add(14);
        newList.add(list);
        newList.add(list1);
        
		System.out.println(streamService.filterEvenNumbers(list));
		System.out.println(streamService.findMaximumNumber(list));
		
		ArrayList<String> str = new ArrayList<String>();
		str.add("Shreee");
		str.add("Ramya");
		str.add("abc");
		str.add("dfg");
		
		
		System.out.println(streamService.convertStringToUppercase(str));		
		System.out.println(streamService.sumOfAllNumbers(list));
		System.out.println(streamService.sort(list));
		System.out.println(streamService.countNumbersGreaterThanTen(list));
		System.out.println(streamService.flatternListOfList(newList));
		System.out.println(streamService.collectDistinctValues(list));
		System.out.println(streamService.joinStringsWithDelimiters(str));
		System.out.println(streamService.combineStreams(list1, list1));
		System.out.println(streamService.findSecondHighestNumber(list));
		
		
		
		
		List<String> stu1SkillSet =new ArrayList<String>();
		stu1SkillSet.add("Java");
		stu1SkillSet.add("SQL");
		stu1SkillSet.add("Communication");
		
		List<String> stu2SkillSet = new ArrayList<String>();
		stu2SkillSet.add("Python");
		stu2SkillSet.add("React");
		stu2SkillSet.add("Communication");
		
		List<String> stu3SkillSet = new ArrayList<String>();
		stu3SkillSet.add("Java");
		stu3SkillSet.add("Angular");
		
		
		Student stu1 = new Student(1,9,"CCC",LocalDate.of(2014,11,20),5,"Male",450,stu1SkillSet);
		Student stu2 = new Student(2,9,"AAA",LocalDate.of(2014,11,19),5,"Female",500,stu2SkillSet);
		Student stu3 = new Student(3,14,"DDD",LocalDate.of(2009,12,04),8,"Male",550,stu2SkillSet);
		Student stu4 = new Student(4,14,"EEE",LocalDate.of(2009,11,10),9,"Female",550,stu3SkillSet);
		Student stu5 = new Student(5,15,"SSS",LocalDate.of(2009,10,8),9,"Female",550,stu3SkillSet);
		
		ArrayList<Student> studentList = new ArrayList<Student>();
		studentList.add(stu1);
		studentList.add(stu2);
		studentList.add(stu3);
		studentList.add(stu4);
		studentList.add(stu5);
		
		Employee emp1 = new Employee("Engg","aaa",25000.00,"Chn");
		Employee emp2 = new Employee("HR","bbb",20000.00,"Blr");
		Employee emp3 = new Employee("IT","ccc",30000.00,"Hyd");
		Employee emp4 = new Employee("Engg","ddd",35000.00,"Chn");
		
		ArrayList<Employee> employeeList =new ArrayList<Employee>();
		employeeList.add(emp1);
		employeeList.add(emp2);
		employeeList.add(emp3);
		employeeList.add(emp4);

		System.out.println(streamService.calculateAverageAge(studentList));
		System.out.println(streamService.groupStudentsByAge(studentList));
		System.out.println(streamService.distinctStudents(studentList));
		System.out.println(streamService.filterStudentsByAgeAndMarks(studentList));
		System.out.println(streamService.getAllSkillSets(studentList));
		System.out.println(streamService.getListofStudentsWithCommunicationAndJavaSkills(studentList));
		System.out.println(streamService.getImmediateDOBOfStudentinEachClass(studentList));
//		System.out.println("last: "+streamService.getFirstDOB(studentList));
		
		
		//Advanced
//		System.out.println(streamService.partitionIntoOddAndEven(list));
//		System.out.println(streamService.concatenateUsingCustomCollector(str));
//		System.out.println(streamService.sumValuesGroupedByProperty(studentList));
//		String s = "abcb";
//		System.out.println(streamService.sumOfEachCharacter(s));
//		System.out.println(streamService.groupStringByLengthSorted(str));
//		System.out.println(streamService.longestStringInAList(str));
//		System.out.println(streamService.findEmpWithHighestSalary(employeeList));
//		System.out.println(streamService.findTopNElements(list,3));
//		System.out.println(streamService.cartesianProductOf2List(list, str));
//		System.out.println(streamService.groupEmployeesByDeptAndCity(employeeList));
//		System.out.println(streamService.findNthLargestElement(list1, 2));
//		System.out.println(streamService.mapWithEmployeesNameAndSal(employeeList));
//		streamService.generateFibonacci();
//		System.out.println(streamService.findMostFrequentElement(str));
//		
		
		
	}

//	Basic examples
//	1. Filter even numbers
//	2. Find maximum number
//	3. Convert String to uppercase
//	4. Sum of all numbers
//	5. Sort a list of Strings
//	6. Count elements greater than 10
//	7. Flattern a list of lists
//	8. Collect distinct values
//	9. Joining strings with delimiters
//	10. Group elements by property
//	11. Combine streams
//	12. Find average age
//	13. Find the second highest number
	
//	14. Filter students of age 15 or age 10 and total marks greater than 500
//	15. Distinct students	
//	16. Get all the skillsets from a list of students	
//	17. Get a consolidated list of female students with good communication skills and male students with good java skills
//	18. Get the student in each class whose birthday is first in the future

	static class Student {
		private Integer rollNo;
		private Integer age;
		private String name;
		private String gender;
		private LocalDate dob;
		private Integer studentClass;
		private Integer totalMarks;
		private List<String> skillSet;
		
		public Integer getRollNo() {
			return this.rollNo;
		}

		public Integer getAge() {
			return this.age;
		}
		
		public Integer getTotalMarks() {
			return this.totalMarks;
		}
		
		public String getName() {
			 return this.name;
		}
		
		public String getGender() {
			return this.gender;
		}
		
		public LocalDate getDob() {
			return this.dob=dob;
		}
		
		public List<String> getSkillSet() {
			return this.skillSet;
		}
		
		public Integer getStudentClass() {
			return this.studentClass;
		}
		 
		public void setRollNo(Integer rollNo) {
			 this.rollNo=rollNo;
		}
		
		public void setAge(Integer age) {
			this.age=age;
		}
		public void setName(String name) {
			this.name = name;
		}
		public void setGender(String gender) {
			this.gender=gender;
		}
		public void setDob(LocalDate dob) {
			this.dob=dob;
		}
		public void setStudentClass(Integer studentClass) {
			this.studentClass=studentClass;
		}
		public void settotalMarks(Integer totalMarks) {
			this.totalMarks=totalMarks;
		}
		public void setSkillSet(List<String> skillSet) {
			 this.skillSet=skillSet;
		}
		
		
		@Override
		public String toString() {
		// TODO Auto-generated method stub
		return this.getName();
		}
		
		@Override
		public boolean equals(Object obj) {
		// TODO Auto-generated method stub
			Student st = (Student)obj;
		return this.getRollNo().equals(st.getRollNo());
		}
		@Override
		public int hashCode() {
		// TODO Auto-generated method stub
		return this.getRollNo();
		}
		Student(Integer rollNo, Integer age, String name ,LocalDate dob,Integer studentClass, String gender, Integer totalMarks, List<String> skillSet) {
			this.rollNo=rollNo;
			this.age= age;
			this.name=name;
			this.studentClass=studentClass;
			this.gender = gender;
			this.dob=dob;
			this.totalMarks=totalMarks;
			this.skillSet=skillSet;
		}
	}
	
	
	
	static class Employee {
		String dept;
		String name;
		double sal;
		String city;
		
		public String getDept() {
			return this.dept;
		}
		
		public String getName() {
			return this.name;
		}
		
		public Double getSal() {
			return this.sal;
		}
		
		public String getCity() {
			return this.city;
		}
		
		public void setDept(String dept) {
			this.dept=dept;
		}
		public void setName(String name) {
			this.name=name;
		}
		public void setSal(Double sal) {
			this.sal=sal;
		}
		public void setCity(String city) {
			this.city=city;
		}
		@Override
		public String toString() {
			// TODO Auto-generated method stub
			return this.getName();
		}
		Employee(String dept, String name,Double sal,String city){
			this.dept=dept;
			this.name=name;
			this.sal=sal;
			this.city=city;
		}
	}

	public List<Integer> filterEvenNumbers(List<Integer> numbers) {
		return numbers.stream().filter(number -> number % 2 == 0).collect(Collectors.toList());
	}

	public Integer findMaximumNumber(List<Integer> numbers) {
//		numbers.parallelStream();
		return numbers.stream().max(Integer::compareTo).orElse(-1);
	}

	public List<String> convertStringToUppercase(List<String> words) {
		return words.stream().map(String::toUpperCase).collect(Collectors.toList());
	}

	public Integer sumOfAllNumbers(List<Integer> numbers) {
		return numbers.stream().collect(Collectors.summingInt(number -> number));
	}

	public List<Integer> sort(List<Integer> numbers) {
		return numbers.stream().sorted().collect(Collectors.toList());
	}

	public Integer countNumbersGreaterThanTen(List<Integer> numbers) {
		return (int) numbers.stream().filter(number -> number > 10).count();
	}

	public List<Integer> flatternListOfList(List<List<Integer>> listOfList) {
		return listOfList.stream().flatMap(List::stream).collect(Collectors.toList());
	}

	public List<Integer> collectDistinctValues(List<Integer> numbers) {
		return numbers.stream().distinct().collect(Collectors.toList());
	}

	public String joinStringsWithDelimiters(List<String> words) {
		return words.stream().collect(Collectors.joining(","));
	}

	public Map<Integer, List<Student>> groupStudentsByAge(List<Student> students) {
		return students.stream().collect(Collectors.groupingBy(Student::getAge));
	}

	public List<Integer> combineStreams(List<Integer> numberList1, List<Integer> numberList2) {
		return Stream.concat(numberList1.stream(), numberList2.stream()).collect(Collectors.toList());
	}

	public Integer calculateAverageAge(List<Student> students) {
		return (int)Math.round(students.stream().collect(Collectors.averagingInt(Student::getAge)));
	}

	public Integer findSecondHighestNumber(List<Integer> numbers) {
		return numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1);
	}
	
	public List<Student> filterStudentsByAgeAndMarks(List<Student> studentList){
		
		Predicate<Student> age10=(Student t)-> {
			return t.getAge()==10;
		};
		Predicate<Student> age15=(Student t)->{
			return t.getAge()==15;
		};
		Predicate<Student> marks=(Student t)->{
			return t.getTotalMarks()>=500;
		};
		
		return studentList.stream().filter(age10.or(age15).and(marks)).collect(Collectors.toList());
	}
	
	public List<Student> distinctStudents(List<Student> students){
		return students.stream().distinct().toList();
	}
	
	public List<String> getAllSkillSets(List<Student> students){
		return students.stream().map(Student::getSkillSet).flatMap(List::stream).distinct().collect(Collectors.toList());
	}

	
	public List<Student> getListofStudentsWithCommunicationAndJavaSkills(List<Student> students){
		Predicate<Student> skillF = t->{
			return t.getSkillSet().contains("Communication");
		};
		
		Predicate<Student> skillM = t->{
			return t.getSkillSet().contains("Java");
		};
		
		return students.stream().filter(skillF.and(t->t.getGender()=="Female").or((skillM).and(t->t.getGender()=="Male"))).collect(Collectors.toList());
	}
	
	public Map<Integer, Optional<Student>> getImmediateDOBOfStudentinEachClass(List<Student> students){
		
//			Function<Student,Integer> age = (s)->{
//				
//				int currentYear=LocalDate.now().getYear();
//				LocalDate dob=s.getDob();
//				Period.between(dob, LocalDate.now());
//				System.out.println((int)Period.between(dob, LocalDate.now()).getYears());
//				return Period.between(dob, LocalDate.now()).getYears();
//			};
//			System.out.println(age.toString());
             
		//
		Function<Student,List<LocalDate>> filter=t->{
			LocalDate dob = t.getDob();
			List<LocalDate> afterList = new ArrayList<LocalDate>();
			List<LocalDate> beforeList = new ArrayList<LocalDate>();
			int year = LocalDate.now().getYear();
			LocalDate currentBirthday = dob.withYear(year);
			if(currentBirthday.isAfter(LocalDate.now())) {
				afterList.add(currentBirthday);
			}
			else {
				beforeList.add(currentBirthday);
			}
			System.out.println("AL: "+afterList.stream().sorted().limit(1).collect(Collectors.toList()));
			System.out.println("BL :"+beforeList.stream().sorted().limit(1).collect(Collectors.toList()));
			if(afterList.isEmpty()) {
				
				return (List<LocalDate>) beforeList.stream().sorted().limit(1).collect(Collectors.toList());
			}
			return (List<LocalDate>) afterList.stream().sorted().limit(1).collect(Collectors.toList());
			
			
		};
		
//	Map<Integer, List<Object>> map1 = students.stream().collect(Collectors.groupingBy((Student::getStudentClass),Collectors.filtering(t->t.getDob().withYear(LocalDate.now().getYear()).isAfter(LocalDate.now()), Collectors.toList())));
		
//		List<Object> values= map1.entrySet().stream().map(k->k.getValue().sort(Collections.reverseOrder(Date::compareTo))).limit(1).collect(Collectors.toList());
//		System.out.println(values);
//		return students.stream().collect(Collectors.groupingBy((Student::getStudentClass),Collectors.filtering(t->t.getDob().withYear(LocalDate.now().getYear()).isAfter(LocalDate.now()), Collectors.toList())));
		Comparator<Student> dobComparator = (Student s1 ,Student s2 )->{
			
			long daysBetweenS1 = DAYS.between(s1.getDob(), LocalDate.now());
			long daysBetweenS2 = DAYS.between(s2.getDob(), LocalDate.now());
			Long difference = daysBetweenS2-daysBetweenS1;
			return difference.intValue();
			
		};
		Predicate<Student> filterOutPastDob = s->
			 DAYS.between(s.getDob().withYear(LocalDate.now().getYear()), LocalDate.now())<0;
			 
			 
		return students.stream().filter(filterOutPastDob).collect(Collectors.groupingBy((Student::getStudentClass),
				Collectors.minBy(dobComparator)));
//				Collectors.filtering(t->t.getDob().withYear(LocalDate.now().getYear()).isAfter(LocalDate.now()),
//						Collectors.toList())));
		
		
		
		
//		return map1;
	

	}
//		
//		return students.stream().collect(Collectors.groupingBy((Student::getStudentClass),Collectors.mapping(filter, Collectors.)));
//	};
		
	
//	return students.stream().collect(Collectors.groupingBy((Student::getStudentClass), Collectors.filtering(t->t.getDob().plusYears((long)Period.between(t.getDob(), LocalDate.now()).getYears()).isAfter(LocalDate.now()),Collectors.toList())));
//};
	
//	public List<LocalDate> getFirstDOB(List<Student> students){
//		return  students.stream().map(t->t.getDob()).sorted().limit(1).toList();}
	
//	public List<LocalDate> getFirstDOB(List<Student> students){
//	return  students.stream().map(s->s.getDob()).sorted(Comparator.comparing(s->s)).collect(Collectors.groupingBy(Student::getStudentClass));};

//	public Map<Integer, List<Student>> getFirstDOB(List<Student> students){
//	return  students.stream().collect(Collectors.groupingBy(Student::getStudentClass, Collectors.filtering(t->t.getDob().set((long)Period.between(t.getDob(), LocalDate.now()).getYears()).isAfter(LocalDate.now()),Collectors.toList())));
//	}
	

	
	
	
	
//	Advanced
//	1. Partition list into even and odd numbers
//	2. Custom Collector for concatenating Strings
//	3. Summing values grouped by property
//	4. Calculate Frequency of each Character in a String
//	5. Group string by length and sort them
//	6. Find the longest string in a list
//	7. Find employees with highest salary using grouping and mapping
//	8. Find top N elements using limit and sorted
//	9. Find the cartesian product of two lists
//	10. Find the Nth largest element
//	11. Grouping by multiple levels
//	12. Collectors.toMap
//	13. Generate fibonacci series
//	14. Find most frequent element in a list
	
	

	public Map<Boolean, List<Integer>> partitionIntoOddAndEven(List<Integer> numbers) {
		return numbers.stream().collect(Collectors.partitioningBy(number -> number % 2 == 0));
	}

	public String concatenateUsingCustomCollector(List<String> words) {
		return words.stream().collect(Collector.of(StringBuilder::new, StringBuilder::append, StringBuilder::append,
				StringBuilder::toString));
	}
	
	public Map<Integer, Integer> sumValuesGroupedByProperty(List<Student> students) {
		return students.stream().collect(Collectors.groupingBy(Student::getAge, Collectors.summingInt(Student::getTotalMarks)));
	}
	
	public Map<Character, Long> sumOfEachCharacter(String characterSequence) {
		return characterSequence.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
	}


	public List<Entry<Integer, List<String>>> groupStringByLengthSorted(List<String> words) {
		 return words.stream().collect(Collectors.groupingBy(String::length)).entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toList());
	}

	
	public String longestStringInAList(List<String> words) {
		return words.stream().max(Comparator.comparing(String::length)).orElse("");
	}

	public Map<String, Optional<Employee>> findEmpWithHighestSalary(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.maxBy(Comparator.comparingDouble(Employee::getSal))));
	}
	
	public List<Integer> findTopNElements(List<Integer> numbers, Integer numberOfElements) {
		return numbers.stream().sorted(Comparator.reverseOrder()).limit(numberOfElements).collect(Collectors.toList());
	}
	
	public List<String> cartesianProductOf2List(List<Integer> numbers, List<String> strings) {
		return strings.stream().flatMap(letter -> numbers.stream().map(number -> letter + number)).collect(Collectors.toList());
	}
	
	public Integer findNthLargestElement(List<Integer> numbers, Integer n) {
		return numbers.stream().sorted().skip(n-1).findFirst().orElse(-1);
	}
	
	public Map<String, Map<String, List<Employee>>> groupEmployeesByDeptAndCity(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.groupingBy(Employee::getCity)));
	}
	
	public Map<String, Double> mapWithEmployeesNameAndSal(List<Employee> employees) {
		return employees.stream().collect(Collectors.toMap(Employee::getName, Employee::getSal));
	}
	
	public void generateFibonacci() {
		Stream.iterate(new long[] {0,1}, fib -> new long[] {fib[1], fib[0] + fib[1]}).limit(10).map(fib -> fib[0]).forEach(System.out::println);
	}
	
	public String findMostFrequentElement(List<String> words) {
		return words.stream().collect(Collectors.groupingBy(word -> word, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("");
	}

}
