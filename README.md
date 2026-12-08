
Farmlnad
=======
**Status**: Under Development. Core Farmlnad functionality implemented.

This mod adds a [Snad](https://modrinth.com/mod/snad)-like block that accelerates the growth of crops that can be planted on vanilla farmland. The Farml**na**d block has inherent growth acceleration, lighting, and durability with respect to vanilla farmland (cannot be trampled or converted to dirt by placing a block on top). It also accelerates growth on redstone tick.

To offset the power that this block provides, crafting requires a netherite hoe (consumed) and several dirt variants (Grass, Dirt, Mycelium, Rooted Dirt). In the near future, I will also add configuration options to alter the behavior of farmlnad to allow for config-based balancing.

I will also be adding some farmlnad variants that provide various other pieces of functionality. You can pick through my thought processes in [BRAINDUMP.md](/BRAINDUMP.md) to see the problems that I'm trying to solve with this mod, as well as the brainstorming of different snags in the design and subsequent ideas for solutions.

Please feel free to read through my code, provide feedback, and contribute if you'd like! I'm new to modding, and I'd love to get an idea of best practices from folks who have shipped successful mods.



Development
=======
Clone this repository. I've had no trouble using IntelliJ Idea for this development, and it's free! There are gradle configurations defined in [build.gradle](/build.gradle) that should help get you up and running.

Acknowledgments
=======
* BlakeBr0: I referenced the [MysticalAgriculture](https://github.com/BlakeBr0/MysticalAgriculture/) and [Cucumber](https://github.com/BlakeBr0/Cucumber/) repositories for examples of code in a production mod to help learn more about the NeoForge APIs.
* Direwolf20 and other contributors: I referenced the [JustDireThings](https://github.com/Direwolf20-MC/JustDireThings/) repository for examples of code related to tick acceleration in a production mod.
* Kaupenjoe: For his [NeoForge modding tutorials](https://youtube.com/playlist?list=PLKGarocXCE1FMoAF23TXkprPCuKmAdcTg).
