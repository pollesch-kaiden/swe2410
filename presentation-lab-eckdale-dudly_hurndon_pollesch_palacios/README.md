Presentation Project, Phase 1
============================================

Introduction
------------

There are thousands of published design patterns, so we cannot cover them all. This assignment gives you experience with reading about a _new_ pattern, building a project to illustrate using that pattern, and presenting the pattern to your classmates. This helps develop the _curiosity_ attribute that is an important element of the [MSOE Mindset](https://www.msoe.edu/the-msoe-mindset/msoemindset/). An important element of this project is to identify a _single_, interesting, non-trivial advantage of the pattern, and to build your presentation so you examine this advantage from multiple perspectives so that your peers will understand a key benefit of using the pattern. You will present your chosen pattern and demonstrate your project during the final lab session.

Phase 1
-------

In this first phase, you will

*   select the pattern you will present,
*   identify your _single_, key advantage of using the pattern,
*   construct an initial slide deck, and
*   describe the application your team will build to illustrate that advantage.

There are several constraints on the application:

*   It must be a JavaFX-based GUI application.
*   It must be written by the team. Your project cannot be based on large amounts of code you have obtained online, and it cannot be based on a project some team member has written previously.
*   All team members must be involved in implementing the application.

The full implementation of the application will not be due until phase 2. The goal in phase 1 is to make plans; implementation will come later.

See below for the discussion of the presentation slide deck that you must create for phase 1. Keep in mind that all teams typically present during the final 120-minute lab, so this gives you a target time limit. Note that the demonstration is near the _start_ of the presentation because it gives important context for your peers when they are trying to understand the pattern. Read through the [other presentation notes](../presentation-phase2) as you construct your phase 1 draft.

As stated above, the presentation is to focus on the single advantage you are highlighting. The idea is that this is the primary takeaway for your audience. Word it carefully: it needs to be memorable. Reinforce this advantage from multiple perspectives such as its use in the demonstrated code, how it is captured in the design, different ways the pattern appears in large, real systems, etc. Note the use of “such as” in the previous sentence! What is appropriate for one presentation may not be appropriate for others. The key is to leave the audience with both a general understanding of the pattern and the key advantage you are highlighting.

In the second phase of the project, you will actually implement your example program that illustrates your one key idea. During this phase, you may make minor changes to your design as you discover new things about your pattern. You will adjust your presentation to reflect these minor changes. You may find it helpful to read [the requirements for this implementation](../presentation-phase2) as you brainstorm.

You will work in teams of three or four as organized by your instructor. How you divide up the work is up to the team, but all must participate in a meaningful way. In particular, everyone must **both** _present_ and _help write_ the implementation. A significant part of your grade will be based on a short report in which you describe how you contributed.

Your project will be evaluated, in part, according to the Exhibit Curiosity SWE2410 Rubric, which your instructor will provide you.

Constraints on selecting a design pattern
-----------------------------------------

Do not pick any of the patterns covered in class: Command, Composite, Decorator, Façade, Factory (in any of its variants), MVC, Null Object (not always covered in class, but not extensive enough to make a good example), Observer, Singleton, Strategy, or Visitor. There are a number of patterns covered in textbooks that _can_ be selected: Builder, Chain of Responsibility, Flyweight/Object Pool, Interpreter (Advanced GoF pattern), Mediator, State, and Twin. But there are _many_ other good choices; see sites like [OODesign.com](http://www.oodesign.com/) and [wikidot](http://designpatterns.wikidot.com/pattern-catalog) for some ideas. You can find more such sites by searching for “catalog of software design patterns”. Cloud patterns, such as those listed at [Microsoft](https://learn.microsoft.com/en-us/azure/architecture/patterns/), are also possibilities, though do not select Functions as a Service (e.g., AWS Lambda), Pub/Sub, or Step Functions since these are covered in class.

Avoid the following patterns:

*   Bridge - this is too similar to Strategy
*   Iterator - this is covered in Data Structures
*   Prototype - this essentially implements cloning and copying in an inheritance hierarchy
*   Template, also known as Template Method - this implements polymorphism for helper methods through inheritance
*   Extension Objects - this overlaps strongly with the Decorator Pattern These patterns have been taken off the list because previous teams have struggled to present them in the past.

Your pattern must be approved by the instructor. Patterns are available on a first-come, first-serve basis. Cloud patterns are fine choices, but should be avoided unless team members have had experience with web-based development.

As you consider the patterns, consider whether there is an interesting, complex advantage of the pattern that you can make simple for your peers. Also consider what “real world” GUI program you could develop to illustrate this advantage. These two ideas will eventually be assessed in the Exhibit Curiosity SWE2410 Rubric under the Exploration and Innovation headings.

Developing your draft presentation
----------------------------------

Develop a draft presentation that includes the following:

*   A slide naming the pattern and all team members.
*   One or two slides motivating the problem your application is to solve and/or motivating the pattern.
*   A slide showing where the demonstration will fit into your presentation, and that slide must be early in the deck. Include mockups for your application; presumably these will not appear in the final presentation. The mockups can be pictures of simple sketches on a whiteboard.
*   A slide which highlights your key point.
*   Slides with UML class diagrams illustrating key design elements of your code, especially the pattern. Diagram must follow the standard for [minimal solution diagrams](https://faculty-web.msoe.edu/hasker/swe2410/UML-standards.html#minimal-solution).
*   Slides that capture the code for key parts of the program. You will not have all of the code at this point, of course, but you should have ideas of what to include. This is preferred over showing code in an IDE since navigating IDEs is relatively slow.
*   A concluding slide reiterating your key points.
*   A reference slide (at the end) listing your citations for any material you used in your presentation. You will _not_ show this slide to your peers, but it will be there for your instructor or anyone who is curious.

The goal of developing a draft at this point is to help ensure your application does illustrate your pattern. We understand you will likely need to make changes to your presentation as you complete the implementation, but it is important to start with a solid structure and the expectation is that the final presentation will not be a complete rewrite. Write the presentation as if the example program already exists. For example, your class diagrams should use names for classes you plan to write in your example program.

The following items are not required, but you should strongly consider including at least some:

*   A sequence diagram
*   A memory diagram
*   A state diagram
*   Cohesion and coupling discussions; these could include types of cohesion and coupling not discussed in class
*   If interesting, a discussion of how responsibilities/identity/behavior/state appear in the pattern
*   Examples of how the pattern is used in industry such as documented cases in which the pattern has appeared in well-known software systems
*   Other ideas that provide a unique perspective well-suited to your key point

All of these perspectives should key into your demo app, showing details from the app rather than abstractions or other example programs that are out there. Sometimes, an additional example beyond your app may also be useful, but should not replace tie-ins to your example application.

Many of these perspectives – especially the required mockups, UML class diagrams and code snippets – can be enhanced by contrasting them to a solution that does NOT use the design pattern. In some cases, you may wish to even implement the alternative solution, e.g., to show a performance advantage of the design pattern or to work out what the alternative is more clearly in your own mind.

Do NOT attempt to describe your entire demo application’s source code in your presentation. Class diagrams should include _only_ those classes that support the goal of illustrating key elements of how the pattern is applied to your project. In particular, do not include all attributes and methods within each class. Likewise, code snippets should be just long enough to illustrate your point. You will may need to develop multiple diagrams and combine diagrams with different code snippets (which may be _on_ a diagram!) to illustrate different aspects of the pattern and the pattern’s key advantage. This is an art. The whole team should review each perspective to ensure the level of detail is just right.

Your presentation will be evaluated according to the Exhibit Curiosity SWE2410 Rubric. As you look at multiple perspectives, focus on the Perspectives and Intellectual Inquiry dimensions of the rubric.

Initial draft wrap-up
---------------------

*   Check the narrative in your slides is coherent. Each slide must follow naturally from the previous one, and the slides must be centered on the one key advantage of your pattern. Avoid filling the deck with spurious details.
*   Keep font sizes comfortably large so they are clearly visible from the back of the room. The minimum size should be 28 points for most fonts.
*   Eliminate any details that you will not have time to talk through. See the discussions about simplifying UML class diagrams and not showing your references above.

Submission
----------

Submit your draft, including the associated code, as directed by your instructor.

***

Presentation Project, Phase 2
============================================

Introduction
------------

This is a continuation of the [first phase](../presentation-phase1) of the presentation project. This phase is to complete the work started in phase 1, particularly focusing on your JavaFX program which illustrates how the key advantage contributes to the software design. You will also finalize your presentation by inserting missing diagrams, adding code snippets, adjusting the presentation based on your instructor’s feedback, and capturing changes needed to strengthen the presentation.

Implementation Requirements
---------------------------

*   You will write all code for your project. In all cases, be sure to properly attribute any code written by someone other than a team member. Where your idea for your example application is inspired by an online source, be sure to share that source with your instructor early in the project.
*   Document each class with its author and primary responsibilities. A significant portion of your grade will be based on this documentation.
*   Ensure all fonts in the application are large enough to be read from the back of the classroom. This generally means font sizes that are at least 50% larger than the default. Any output you want your audience to view must be on a JavaFX window, not a console. Make good user experience (UX) choices fitting to your application.
*   Check that the application is “real”. That is, that it makes sense as the part of a larger application. Changes on the screen must be more than just a change from one graphic to another; there must be behavior in the application that is affected by user inputs. Discuss with your instructor if you are not sure what this means.

Finalizing Presentations
------------------------

*   Presentations should be between 10 and 15 minutes long (before questions). If you discover your presentation is too short as you practice it, delve a little deeper into the pattern and/or examine whether your key advantage was stated too narrowly.
*   Review the requirements for the presentation shared at the start of the project.
*   Practice the full presentation and be sure it fits within time limits.
*   Ensure the presentation uses large fonts. In most cases, 22-point font should be considered a minimum. In some cases, however, the minimum is a 30-point font. When the presentations are in a classroom, go to that classroom and check that your full slide deck and any examples are easily read from the back row.
*   Before the presentation: run the code on the presentation laptop and make sure it is working, then do not make any changes to it.
*   Presentations will be given during the last lab period of the term. Your instructor will announce the order at the start of class. All teams must be ready to present at the start. Working on your presentation during other presentations is not allowed.

Evaluation
----------

You will be evaluated on the effectiveness of your presentation, including defining your terminology, tying concepts to the examples you provide, and highlighting the key advantage. The presentation is to be targeted at your peers: students who have studied design patterns but may have no knowledge of the pattern you are presenting. While the final grade will include many factors, a primary portion will be based on the SWE2410 Exhibit Curiosity Rubric:

*   _Exemplary_: the pattern and associated demonstration program are well-described in a way that is understandable by peers, and the presentation reinforces clear goals.
*   _Accomplished_: the pattern and associated demonstration program are well-described in a way that is understandable by peers.
*   _Proficient_: the pattern and associated demonstration program are adequately described in a way that is understandable by peers.
*   _Developing_: the pattern and associated demonstration program are partially described, possibly lacking needed information or being overly technical.
*   _Beginning_: the pattern and associated demonstration program are not sufficiently described to explain their purpose. Be sure to address any comments made by your instructor based on earlier drafts of the presentation.

Submission
----------

Submit your revised slides for your presentation presentation to Canvas. In addition, ensure that the source code for your demonstration project is pushed to the git server on the main branch. Finally, submit individual reports as directed by your instructor.