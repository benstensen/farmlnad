## Brain Dump
### Motivation
* Like snad, but for farmland (land → lnad)
* Alternative to crouch grow / watering cans
* Snad is limited but farmlnad can be used for every crop that could be planted and grown on vanilla farmland

### Ideas / Considerations / Snags
* Balancing (might be overpowered)
  * Add config to help rein it in
    * E.g., enable / disable for Mystical Agriculture crops
    * Acceleration rate / probability
  * Add fair recipe to make it nontrivial to obtain
    * **Idea**: 4 dirt + 1 netherite hoe
* Usual conditions for plant growth
  * Light levels: Should farmlnad emit light / help bypass a light check?
  * Moisture: Should farmlnad supply its own moisture?
    * If it doesn't, then I would need different textures for different levels of wetness (wet or not wet), and functionality dependent on the moisture level
      * There would be no reversion to a base block, like how non-moist vanilla farmland turns back to dirt
    * It would probably be easiest to just have it moist at all times
* \[Item]-Rich Farmlnad: craft different items with farmlnad to add different effects to farmlnad
  * \[Iron/Gold/Diamond/Netherite]-Rich Farmlnad: Upgrades base functionality (acceleration/probability)
    * Naming idea: \[Rich / Richer / Richest] Farmlnad
      * Instead of being rich in a fertilizer, it's *materially* rich, haha
      * Emerald → Diamond → Netherite
  * Hopper-Rich Farmlnad: If there is a suitable inventory below, harvest and place drops of planted crop into that inventory
    * Directionality? Does the inventory have to be below, or should Hopper-Rich Farmlnad include N/S/E/W/D orientation?
      * Down-only is an easy starting point
    * Am I just reconstructing hopper botany pots from first principles? lol
  * Ender-Rich Farmlnad: Teleport drops to a nearby inventory?
    * Which nearby inventory?
      * Nearest → I wouldn't need to create a linking tool
        * A linking tool feels out of place for this mod
        * If there's multiple inventories that equally minimize the distance between the inventory and the farmlnad, just choose the first one
  * Sculk-Rich Farmlnad: Groups of adjacent SRF blocks with identical crop types synchronize their growth
    * This feels niche and a little silly, I probably won't do this one
    * Maybe the way to make this useful is to allow farmlnad to conduct redstone signals, so one redstone signal used on a single block of farmlnad can drive growth in a patch of farmlnad
      * But this feels like it'd be more appropriate to have as "Redstone-Rich"
* Textures
  * I don't exactly like that snad is indistinguishable from sand
    * Different color? Or perhaps stud-type design at four corners of the top face of the block
      * Stud-type design can extend to \[X]-Rich Farmland too
* Performance
  * I don't want this thing to tank server performance
* Integrations
  * Mystical Agriculture
  * Productive Farming
    * Or whatever it's called. The one that adds mutability / speed / yield stats
      * That is what it's called
    * License is ARR, boo
  * Harvested by machines that harvest crops, e.g. from Industrial Foregoing
  * Use of farmlnad as a growing block in a hopper botany pot / cloche / etc.
  * Weirdo situations that use underwater growing, like in Oceanblock
* Licensing of Snad mod
  * Snad by Robrit is all rights reserved, so I can't just go and take heavy inspiration from their code.
    * I'm going to try to do clean-room design
    * I don't think I even need the functionality to be a 1:1 adaptation for farmlnad, and I think that writing my own toned-down custom version could help balance the farmlnad block
* Licensing of this mod
  * Would be an honor to have other devs contribute to / modify my code
  * On the fence about whether I want anyone making money on it, getting sharked by AI bros, etc.
* AI Usage
  * I don't want to use any AI to write code for this mod

### Technical Details
* I'll look at Mystical Agriculture for inspiration on class hierarchies as it relates to crop-compatible blocks
* Not sure on other tech details, I need to do a bit more poking around with the dev :3

### (Probably) Useful Resources
* `net.minecraft.world.level.block.FarmlandBlock`
  * `FarmlandBlock#tick` & `FarmlandBlock#randomTick`
* `net.minecraft.world.level.block.CropBlock`
* [Mystical Agriculture - GitHub](https://github.com/BlakeBr0/MysticalAgriculture) (MIT License)
  * `com.blakebr0.mysticalagriculture.block.MysticalCropBlock`
  * `ICropProvider`
* [Cucumber - GitHub](https://github.com/BlakeBr0/Cucumber) (MIT License)
  * `com.blakebr0.cucumber.item.BaseWateringCanItem`
    * Inspiration for how to give the planted crop a nudge to grow a bit
* [ImmersiveEngineering - Github](https://github.com/BluSunrize/ImmersiveEngineering)
  * License is permissive enough for me to learn from their code
  * Want to look at this to get a good idea of integrations
* [NeoForge documentation](https://docs.neoforged.net/docs/gettingstarted/)