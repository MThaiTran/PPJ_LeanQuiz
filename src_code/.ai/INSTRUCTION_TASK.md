Takes src/main/java/com/leanquiz/modules/economy as input,
The problem is in src/main/java/com/leanquiz/modules/economy/chest/ChestService.java for example,
This is currently use the direct-service approach, but we want to refactor it to use the implementation approach. The implementation approach involves creating an interface for the service and then implementing that interface in a separate class. This allows for better separation of concerns and makes it easier to swap out implementations if needed. 
To refactor, follow these steps:    
1. Create an interface called ChestService in the same package (src/main/java/com/leanquiz/modules/economy/chest).
2. Move the method signatures from the existing ChestService class to the new interface.
3. Create a new folder impl in the same package (src/main/java/com/leanquiz/modules/economy/chest), and add class called ChestServiceImpl that implements the ChestService interface.
4. Do that refactor for all the package in src/main/java/com/leanquiz/modules/economy, not just chest, but also for other services like EconomyService, etc.
Ref:
- src/main/java/com/leanquiz/modules/economy/chestitem
- src/main/java/com/leanquiz/modules/economy/chest
- src/main/java/com/leanquiz/modules/economy/economymanager
- src/main/java/com/leanquiz/modules/economy/item
- src/main/java/com/leanquiz/modules/economy/itemtype
- src/main/java/com/leanquiz/modules/economy/useritem