OOP - PRACTICAL TASK 3
Inheritance, Composition and Aggregation

Student: Maidankhan Adilet
Group:   SE-2605


PART 1. COMPARISON TABLE

+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Criterion          | Inheritance                 | Composition                 | Aggregation                 |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Relationship       | is-a                        | part-of (A owns B)          | has-a (A uses B)            |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Meaning            | A subclass is a specialized | One object is an essential  | One object has another,     |
|                    | version of its superclass   | part of another object      | independent object          |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Java               | extends keyword, super(...) | final field, object is      | Ordinary field, object is   |
| implementation     | call                        | created inside the owner    | passed from outside (setter |
|                    |                             |                             | or constructor)             |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Lifetime           | A subclass object already   | The part lives together     | Both objects survive        |
|                    | includes the superclass     | with its owner              | individually                |
|                    | state                       |                             |                             |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Can it be changed  | No, the superclass is fixed | No in this example: the     | Yes, the object can be      |
| at runtime?        | in the code                 | engine field is final       | replaced or absent          |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Coupling           | Strong: subclass depends on | Medium: the owner creates   | Weak: the objects are       |
|                    | superclass                  | and manages the part        | independent                 |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| How many?          | Only one direct superclass  | Any number of parts         | Any number of objects       |
|                    | in Java                     |                             |                             |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Code reuse         | Subclass reuses and         | Owner delegates work to its | One object can be reused by |
|                    | overrides superclass        | part                        | several others              |
|                    | methods                     |                             |                             |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| When to use        | There is a true is-a        | The whole cannot exist      | The objects are linked but  |
|                    | relationship                | without the part            | independent                 |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Lecture example    | Employee is a               | Car owns an Engine          | Car has a Driver            |
|                    | CommunityMember             |                             |                             |
+--------------------+-----------------------------+-----------------------------+-----------------------------+
| Example in this    | Car and Truck extend        | Car creates its own Engine  | Car receives a Driver via   |
| project            | Vehicle                     |                             | setDriver()                 |
+--------------------+-----------------------------+-----------------------------+-----------------------------+

Conclusion:
Inheritance describes what an object IS. Composition and aggregation describe
what an object HAS. In composition the owner controls the part, while in
aggregation both objects are independent.


PART 2. CODE EXAMPLES (folder src)

Inheritance: Vehicle.java, Car.java, Truck.java
Composition: Car.java, Engine.java
Aggregation: Car.java, Driver.java
Demo:        Main.java

How to run:
  javac -d out src/*.java
  java -cp out Main
