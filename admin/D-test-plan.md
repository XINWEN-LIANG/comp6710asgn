
# Test plan

## List of classes

* List below all classes in your implementation that should have unit tests.
* For each class, list methods that can be tested in isolation.
* For each class, if there are conditions on the class' behaviour that cannot
  be tested by calling one method in isolation, give at least one example of
  a test for such a condition.

It is ok to omit trivial methods (for example, setters and getters), and
classes that have only trivial methods.

### List of tests
#### Class: `DiceRolls`
* `checkAmount(Colour colour, int requiredAmount)`: Test if the method correctly checks whether there are enough dice of the specified color.
* `roll()`: Test if the roll method returns the correct number and types of dice.
* `use(Dice colour, int amount)`: Test if the method successfully consumes the required number of dice of the specified color.
* `pick(Dice colour)`: Test if the method correctly allows picking a dice of the specified color.
* `reRoll(int index)`: Test if the method successfully re-rolls the dice at the given index.
* `changeColour(char originalColor, char targetColor)`: Test if the method successfully changes the dice from the original color to the target color.
#### Class: `AbilityTrack`
* `isUnlocked(int index)`: Test if the method correctly checks whether the specific index in the track is unlocked.
* `isFull()`: Test if the method correctly identifies whether the ability track is fully filled.
#### Class: `Facade`
* `rotate()`: Test if the method correctly rotates the facade's shape by 90 degrees clockwise.
* `rotateTimes(int times)`: Test if the method correctly applies multiple 90-degree clockwise rotations based on the input number of times.
#### Class: `FacadeSheet`
* `use(int x, int y)`: Test if the method correctly marks a specific position on the finite part as used.
* `isUsed(int x, int y)`: Test if the method correctly checks whether a specific position on the facade has already been used.
#### Class: `Player`
* `chooseFacade(Facade facade)`: Test if the method correctly selects a facade based on the dice results.
* `draw(Facade facade, int x, int y, int rotateTimes, PlayerSheet playerSheet)`: Test if the method validly draws the selected facade on the building.
* `chooseDice(char color)`: Test if the method correctly allows another player to choose a dice of a specific color.
* `activateBonus(Colour color, int useTimes)`: Test if the method correctly activates the bonus ability to add virtual dice of the specified color.
* `useAgain()`: Test if the method correctly triggers the "use again" ability, allowing a facade shape to be reused.
* `reRoll(boolean[] chosenDice)`: Test if the method correctly re-rolls the chosen dice, updating the dice result based on the input boolean array.
#### Class: `PlayerSheet`
* `addScore(char[][] building, int index)`: Test if the method correctly calculates and adds the score based on the building's state for a specific row or column.
* `markAbilityTracks(char color)`: Test if the method correctly marks the specified ability track based on the given color.
* `markX(int x, int y)`: Test if the method correctly marks a specific grid on the building with an 'X'.
* `noX()`: Test if the method correctly fills the current shape with 'O's and removes any 'X's, then recalculates the score.
* `oneX(int x, int y)`: Test if the method correctly marks an 'X' at the specified coordinates.
### Cannot be tested by calling one method in isolation
#### Class: `Player`
* **Condition:** `chooseFacade(Facade facade)` and `draw(Facade facade, int x, int y, int rotateTimes, PlayerSheet playerSheet)`  
  **Test Scenario**: After a player successfully selects a facade, then it can be correctly placed on the PlayerSheet.  
  **Test Focus**: Ensure that chooseFacade() returns a valid facade and verify that draw() can correctly place the facade in a valid position based on the selected facade.