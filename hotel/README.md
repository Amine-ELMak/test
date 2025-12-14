# screenshots of printAll() and printAllUsers()
to get the same output, please run the AcceptanceTest class inside /test

![Output Screenshot](src/main/resources/Capture.JPG)

# Design Questions
### 1) all the functions inside the same service ?
In this implementation, all functions are placed inside a single Service class.

This approach is not recommended for a real-world scalable system, Putting all responsibilities in a single service violates the Single Responsibility Principle.

In a real-world project system, these functions should be separated into dedicated services for each entity.

### 2) Design of setRoom() function
In the current design, Rooms are mutable and can be updated using the setRoom() function, but when storing booking data 
we store a **snapshot** of the room information, this maintains a clean bookings **history**.

#### Alternative approaches :

- for example instead of storing a single price value in a Room, we can have a list of PriceSchedule(price, startDate, endDate) which then we can cross with the user checking and checkout to calculate the price of his reservation
this implementation is more complex to implement, but it's more beneficial in long term in my opinion
- another approach is we can make Rooms immutable add a version attribute, this way when a room is updated, it creates a new one with a different version number and the old version is archived. 
the Booking entity must reference the specific version ID of the Room that was active at the time of reservation
this approach isn't the best one in my opinion because it requires version lifecycle management, and is not memory optimized.