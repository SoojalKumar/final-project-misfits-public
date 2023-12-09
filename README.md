# Zero-G Survival
Zero-G survival is a fast paced, management/survival game set in the vacuum of
space. The player assumes the role of a lone, stranded astronaut trying to make
it to a space station that can help repair his critically damaged ship. Your
oxygen is running out, you’re stuck in an asteroid field, and you have no idea
how far you are from the nearest space station. Make sure to manage all of your
resources, and good luck!


Zero-G survival currently has a minigame for its main power system, the reactor.
The player must individually give power to each part of the ship via connecting
wires to nodes in order to use those functions of the ship. Putting more wires
into the engine causes the ship to be able to move faster, but consumes more
power.

There are also minigames for a sonar system, an oxygen system, and a weapons
system. These minigames cause the ship to recharge its sonar beam (right
clicking while moving the ship), restore the ship's oxygen levels (blue bar in
the top left of the ship screen), or reload a shot into your ship’s weapons
system (spacebar in the ship screen). 


As of the moment, we have yet to implement a functioning airlock to repair the
ship, so for now the damage is permanent. The only obstacles in space at the
moment are asteroids, as rogue AI ships and aliens were not able to be
implemented. We are planning on adding a win condition in the near future, but
for now the game is endless survival until you eventually perish.

The game can be played by running the main function. I will give a short
tutorial here so some of the minigames/ship functionalities make more sense.

# GENERAL GAMEPLAY
The left side of the screen represents the player inside of the ship, and the
right side of the screen represents the view of your ship in space. You move
using WASD inside of the ship, and click e on various elements to interact with
them. Interact with these elements using your mouse. You can always get out of
them using the e key. The right side of the screen shows your spaceship, which
can be moved by left clicking on where you want to go. In order to move, you
must first give your engine power, which I will talk about in the minigames
section. Right clicking in the right side of the screen shoots your sonar beam,
eliminating a cone of static for a short period of time so you can see the
asteroids you are supposed to dodge. Clicking the spacebar shoots a gun that can
destroy an asteroid. On the right side you will also see a green and blue bar.
The green bar shows your ship’s health, and the blue bar shows your oxygen.
Reaching 0 in any of these values will end your game and result in death.

![Screenshot of reactor minigame](media/ReactorSetup.png)

![Screenshot of gameplay with radar beam](media/ShootingRadar.png)

# MINIGAMES
Minigames are shown by the text inside of the ship that you can click e on.
Functioning minigames are currently: Reactor, Oxygen, Weapons, and Sonar. 


## REACTOR
When inside of the reactor, you can drag wires down from nodes on the left side
to power functionalities of your ship. Without power, no part of your ship can
function. Giving extra power to your engine will cause it to move faster, but
other parts of your ship only need one wire of power to function properly. 

The reactor was supposed to overheat if too many wires were being used at once,
however we never implemented that, so do not worry about it for now.


## OXYGEN
When inside of the oxygen vent, the goal is to clean up the filter inside so you
can restore the oxygen flow into your ship.

First, unscrew all 4 screws in the corners to pry open the exterior. Then, click
on the vent exterior to move it downwards and expose the filter. Begin to drag
your mouse across the filter until all of the visual dirt is removed. When it
seems clean, put the vent exterior back on by clicking it, and screw in all 4
screws back again by clicking the black spots of the corners. This will refill
your oxygen meter.


## SONAR
When inside of the sonar screen, the goal is to line up the central blue arrow
(dial) to the number labeled in the top left. You do this by holding the mouse
on the center dial, and spinning it until it’s around the number labeled. Then,
click on the red button to try to complete the minigame if the dial is properly
lined up. This will reset the sonar beam.


## WEAPONS
When inside of the ship's weapons system, the goal is to replace the batteries
used to charge the gun. To do this, click on the gun to pump out a dead battery,
and click on the wires to pump out a new battery. Put the new battery into the
gun, and the old battery into the charging station to recharge the gun.