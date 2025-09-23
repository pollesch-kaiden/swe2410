  Lab: Designing a Garden

  

SWE 2410, Lab 3: Designing a Garden
===================================

This assignment spans two labs. You will do just the initial design and write just a bare minimum of code for this lab. A more complete implementation will be required for the next lab. Both lab assignments will be done in teams.

You have been asked to build a simple gardenlab3 simulator for a botanist. In this simulator, bees visit flowers for food and flowers can drain energy. The gardenlab3 will be shown from above with bees moving through the flower bed; there is no need to show how tall the flowers are. The intent is that a botanist could start with this code and build a simulator that allows mixing different types of flowers and bees. The project will give you experience with identifying a problem domain and using this to build an implementation.

Requirements
------------

This section specifies the **full** requirements for your project. You will implement only a portion of these for this lab. Read through these so you have a full picture of the project

*   Your system must be a JavaFX application.
    
*   Design all windows so they are at most **700 pixels high** and **1000 pixels wide**. This is important so we can grade your solutions on school laptops using the default resolution.
    
*   You will implement various types of bees that move in specific patterns. Each bee moves forward one step for each “tick” of time. You can think of a tick as a particular number of seconds, but it will not matter what the precise number is. In your simulation, pressing the right arrow key moves the simulation forward one tick. It is required this be the right arrow key; having some students use another key makes the assignment too hard to grade.
    
*   Bees are to move a programmer-specified distance each tick. Select a distance, such as 10 pixels, that allows bees to move reasonably quickly across the screen without having to press the key a ridiculous number of times.
    
*   Bees will land on simulated flowers whenever they pass within a certain distance of the flower. Use Euclidean distance ![\sqrt{(x_1 - x_2)^2 + (y_1 - y_2)^2}](euclid.svg) between the (approximate) centers of objects to determine how close a bee is to a flower, and assume a bee always lands on a flower if it the distance between the two of them is less than the width of the bee’s image.
    
*   Bees have an energy level that decreases on each move. Bees should start at an energy level that would allow them to cross the screen multiple times if they lose one or two points on each move. However, do not allow bees to go too far before reaching zero points (death for the bee); bees are not immortal.
    
*   The simulation will have a flower bed containing at least two types of flowers: one that provides a given number of units of energy (in the form of nectar) and one that drains energy from visitors. This behavior must change over time for at least one of the types of flowers; for example, you could have a type of flower ignore every other visitor or change how much nectar a flower gives.
    
*   Include at least two types of bees, with multiple instances of each.
    
*   One of the bees must pick a flower at random and then move towards that flower. The bee will then move towards the flower until it reaches it, then a new flower is picked. _Do not_ implement this as a bee that just moves randomly; no bee would move in that way. The logic of having a target flower that changes is important to the assignment. Allow this bee to encounter flowers along the way to the target (as described in the distance calculation above).
    
*   Another bee must have a different pattern such as flying straight to a flower, moving back and forth across the screen (covering the full gardenlab3), a spiral, or large zig zags. Again, random movement is not interesting; follow some reasonable pattern. This bee must _not_ target a specific flower; it must simply follow a pattern.
    
*   Each bee must have a simple, distinct graphic along with a graphical and numerical display of its energy level. Display the energy level in two ways: as a number (which must be appropriately sized and colored to so as to be clearly visible) and as a health bar (a line showing how close the bee is to dying). The health information must be on the screen near to its bee and it must move _with_ the bee. As in the checkers lab, all of the graphics related to a moving component can be maintained in the same class. The class can maintain each component individually or use a JavaFX `Pane` class (such as `VBox` in the provided sample code - see below). Talk to your instructor if you are unsure how to implement this.
    
*   When the program starts up, display 10 flowers and 5 bees. Provide a way for the user to adjust the number of bees and flowers in the gardenlab3 so they can experiment with different population mixes. When there are very few flowers relative to the bees, the bees should die quickly. When there are many flowers, the bees should live a long time. It is expected that there would be support for up to dozens of bees and dozens of flowers of different types.
    
*   A collection of JPEG images is being provided; you can use these for your bees and flowers or you can provide your own.
    
*   Flowers must also have simple, distinct graphics. In the cases of flowers that change their behavior over time, provide some type of graphic to indicate the status. It could be a simple +/- symbol, a countdown timer, or some other indicator showing the flower’s status. Do **not** include a health bar for flowers since they do not die.
    
*   On your primary window (scene), include a box that displays a legend showing the types of flowers and bees (graphically) and briefly explaining the behavior of each. This is needed so instructors can verify the behavior.
    

Process and design constraints
------------------------------

*   Your solution must include at least one interface or abstract class that the team writes.
    
*   You are _not_ required to apply any design patterns, but you can if you wish. Be cautious, however; adding a design pattern involves more code, and this lab already has a number of complex elements.
    
*   The above requirements give some flexibility on how bees and flowers behave. You can implement alternatives, but they must have behaviors that are at least as complex as the behavior described in this writeup. For example, the random movement bee tracks the target flower so that the flower does not change until the bee arrives. _Do not_ include a “user-guided” bee; the goal is to encapsulate how different types of bees move, not to create a search-and-destroy game.
    
*   Each group member is expected to complete a fair share of the work. Each group member needs to check in interfaces to his or her classes early in the project, and each must complete an initial version of his or her portion before the next lab session. Failing to complete your portion will make it difficult for us to assign you to groups in future labs, making it difficult for you to satisfy course outcomes. An important part of this is to push your work to the shared git repository on a regular basis. Do not wait until the due date to start committing and pushing your work!
    
*   Assuming all team members are contributing, all team members will receive the same grade on the lab. This means it is important that all members review the work to make sure all requirements are satisfied. Instructors do reserve the right to assign different grades to each member of a team when necessary.
    
*   The distributed code uses the package name `gardenlab3` and has the start class `Main.java`. Do not change this. **In addition**, do **not** place all .jpg files at the top folder as shown with `bee-1.jpg`. Yes, there is value in using folders for these types of files, but this often results in code not building for instructors. Do not change the project structure dramatically so instructors can grade this assignment.
    

Submission
----------

As discussed above, you do not have to implement the full set of requirements for **this** lab. Instead, submit the following:

*   A _single_ PDF that includes all of the following:
    1.  The full names of all people in your group.
    2.  A domain-level class diagram as defined by the domain-level [UML Standards](https://faculty-web.msoe.edu/hasker/swe2410/UML-standards.html) document. Draw this diagram in Enterrise Architect unless your instructor allows another method. Be sure to include either attributes or methods (or both) for every class, and be sure that all classes are associated with at least one other. Review a draft of diagram with your instructor by the end of the lab period to ensure you have the correct elements and structure. **Warning**: JavaFX elements such as controllers and menus are _not_ domain classes! For this lab, domain classes capture objects that (say) a botanist would know about.
    3.  The list of responsibilities (that is, requirements) for each domain class. The quality of your responsibilities will be an important part of your grade. These should generally be written using the pattern “The XXX class is responsible to….” For bees and flowers, the behavior each is modeling (such as a flower’s effect on bees) is an important part of the responsibilities. As an example, the two responsibilities of a checkers piece in lab 1 might be “to determine whether a move is legal and to show the state of the piece after the move is completed.”
    4.  One of your bees targets a random flower and moves in a direct line to that flower. Draw a sequence diagram capturing the user clicks on the right arrow to have the bee execute one step to reach a targeted flower, interact with that flower, select a new flower, and then have the user click right arrow again so the bee executes one step towards the new flower. For the purposes of the diagram, assume the gardenlab3 has just one bee and two flowers. Remember that the items at the top of the sequence diagram are _objects_, not classes; be sure to name each object. See [the EA resource page](https://faculty-web.msoe.edu/hasker/resources/ea.html#sequence) for directions to create a sequence diagram.
    5.  A paragraph or two describing how each team member will contribute to the implementation. This could be lists of classes to be implemented by each or some other breakdown.

*   An initial version of the system that builds using IntelliJ in a Git repository. At a minimum, your initial version must create a JavaFX form and display a bee or flower. Be sure to check in the _full_ project, including both the `src` and `.idea` folders but _not_ `.idea/workspace.xml` or `.class` files. Be sure you have the [standard, global gitignore](https://faculty-web.msoe.edu/hasker/resources/git) file on your machine. If everything is checked in correctly, your instructor and teammate(s) will be able to open the project in IntelliJ without setting any additional configuration. Ask if you need help!
    *   Do _not_ use Enterprise Architect (EA) to auto-generate the code. If you do, EA introduces a lot of elements that are only useful if you maintain the full code in EA, and the useful code EA does generate (headers) is too limited to be useful. If you do auto-generate the code, make sure you delete the meaningless things such as comments with ID numbers and finally declarations.

*   Be sure any code you intend your instructor to grade is on the **main** branch. Using branches on a small project like this is not very useful.
    
*   Your instructor will publish additional submission requirements.
    

The final, more complete implementation will be due as [next week’s lab](../4/).

Support Files
-------------

*   [`garden_jpgs.zip`](garden_jpgs.zip): Images you can use for your flowers and bees.
    
*   [`bee_simulator.zip`](https://faculty-web.msoe.edu/hasker/swe2410/samples/bee_simulator.zip): sample code illustrating placing an image on a panel and using arrow keys to move it around. Your solution will differ from this in many ways, but key ones include capturing the location in domain level objects (rather than having “free floating” variables like `beeXLocation`) and you will use the arrow key to move forward in the simulation rather than direct objects. But this code contains lots of elements that will be useful in your solution.
    

Frequent Issues
---------------

*   **When I try to run the program I get a message like “Module javafx.controls not found.”** This likely means you need to update the VM Options in the run configuration to match the path to your installed copy of JavaFX.


# SWE 2410, Lab 4: Planting the Garden

* Implement the system you specified in [the previous lab](../3). All team members must contribute to this implementation. Be sure to fix any issues identified by your instructor during their review of the previous lab.
* You can use SceneBuilder to update the `bee_simulator.fxml` file or you can edit it directly. If you edit it directly, be careful; errors from loading broken `.fxml` files are often vague. Rebuild your solution after each small change to make sure the program still runs.
* Randomly generate the locations of the bees and flowers. Ask if you need help with this!
* Allow the user to adjust the number of bees and flowers. The user should be able to enter 0 for both, and allow at least 100 of each. Note the default will be the same as in the previous lab. A slider is a good way to implement this feature, but a simple text box is fine. Just ensure that the default for either the slider or the text box matches the default numbers defined in the previous lab.
* Your implementation will have a number of parameters that are somewhat arbitrary such as how far a bee moves on each step and how much energy is drained when a bee encounters a “bad” flower. Experiment with different values so a simulation with a reasonable number of bees and flowers illustrates all of the behaviors and all bees die off within about 30 seconds (while pressing the arrow key continuously). As an example of a parameter that might need adjusting, if bees gain too much energy from flowers then the bees will never die, but if they lose too much while flying between flowers then they die too quickly.
* Check that your user experience is reasonable. For example, the number of bees and flowers should be adjustable on the main screen, either with a text box with a default or a slider. Ensure focus is on the right element so pressing the arrow key does not require clicking somewhere else first. The image legend (showing types of bees and flowers) should be placed (possibly in a separate window) so that the garden space is as large as possible. In general, ensure the program’s user experience is consistent with what you would expect on Windows. To make this happen, you will want to call
  `setFocusTraversable(true)` and `requestFocus` on the main panel after responding to user input changing the number of bees and flowers.
* Check that your solution meets your instructor’s coding standard. Document responsibilities for classes, but you do *not* have to write Javadoc for methods.
* Check your project in to the Git repository as in the previous lab. Remember all changes need to be committed and pushed to the **main** branch.
* Check out your project in a **new** folder and ensure it builds. This helps ensure you did not fail to check in a critical file and that files are in the correct location. Mistakes in this often lead to losing points for easily-corrected issues.
* When you are finished, create a **`PDF`** containing the following:

  + An updated domain diagram capturing any domain level attributes and operations in addition to the classes. You do *not* have to document everything. In particular, do *not* document `Main.java`, container types, JavaFX classes, or other elements that are important to developers rather than users. Do *not* use reverse-engineering to generate this diagram.
  + A paragraph describing any significant changes to the design such as classes you added. Recall that you do not have to introduce design patterns into this lab.
  + Screen shots of solution in action. You do not have to capture every behavior, but do capture that bees move in the correct directions and that they change energy levels. Be sure to describe what the screen shots show. Also include one or more screen shots, with many flowers and bees, that show how a botanist might use the program to answer their questions.
  + A paragraph describing who implemented which portions of the system.
  + A discussion of any known problems, either in the implementation or the design. Typically, documenting known problems reduces the penalty.

You will upload this PDF to Canvas. You can use MSWord or similar tools to create the PDF.

See Canvas for any additional submission instructions.


# SWE 2410, Lab 5: Decorating the Garden

For this lab, you will introduce the Decorator Pattern into the bees and
garden system you wrote for [the previous lab](../4). Each team member must
introduce at least one decorator, but you can implement additional decorators
if you like. Be sure to fix issues identified in the previous lab as well. The
intent is that this would be done using the same groups as the previous lab;
if this would be difficult for you, talk to your instructor as soon as
possible.

At a minimum, each group must use the Decorator Pattern for *one* of the following:

* Modify the flower class(es) to use decorators to implement providing
  energy, draining energy, and varying the behavior over time.
* Modify the bee class(es) to use decorators to capture how the bees move
  differently.
* Introduce a pollinator bee that makes a flower “go to seed” so it no
  longer provides energy or drains energy from other bees.

In each case, the decorator should include modifying the image to capture
the changes or differences. If you used the Strategy Pattern in the
previous lab for your chosen modification, you will need to remove the
Strategy Pattern code, or choose a different modification.

As stated above, your group must implement at least one of the decorators in
the previous group. Your group could implement multiple ones, or they could
use the Decorator Pattern to introduce one or more of the following:

* Add decorations to the garden in the form of trees and weeds. This would
  be controlled by the user in some reasonable way such as sliders
  indicating the number of each.
* Modify the bee’s image to show that it has low energy and is about to
  perish. This could be shown visually by overlaying graphics or adding
  visual elements such as thermometers.

Each student in the group must implement at least one, distinct decorator.
When applying the decorator pattern, do not forget that the object being
decorated *must* be an `interface` class. Suppose your interface has concrete
implementations A and B, and suppose A and B have common methods. You could
create an abstract class derived from the interface and derive A and B from
that abstract class; this would give you somewhere to put the common
method. In addition, be sure the generic decorator has “decorator” in the
class name to make it obvious where you are applying the pattern.

## Submission

* Ensure that your user experience is still appropriate. This includes making
  it easy for your instructor to verify the new features in half a minute or so.
* As for the previous lab, meet your instructor’s coding standard. At a minimum,
  your classes must include documentation about their responsibilities.
* Push your changes to your Git repository, continuing to work on the **main** branch.
* When you are finished, create a **`PDF`** capturing what you accomplished. Your instructor may have specific requirements to meet, but if the instructor does not specify then your PDF must contain the following:

  + A minimal-solution diagram capturing the domain level classes (with attributes and operations) and including how you implemented the Decorator Pattern. As before, do not include the `Main` class or JavaFX classes, and do not reverse-engineer your solution to create this diagram.
  + Screen shots of your solution in action. You do not have to capture every behavior, but do capture that bees move in the correct directions and that they change energy levels. Be sure to describe what the screen shots show.
  + A paragraph describing who implemented which decorator or decorators and your experience with doing that implementation.
  + A discussion of any known problems, either in the implementation or the design. Typically, documenting known problems reduces the penalty.
    You can use MSWord or similar tools to create the PDF. Upload it to Canvas when done.
* See Canvas for any additional submission instructions.

