<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/header.png" width="1024"/>

<hr align="center"></hr>

<h1>What is MoreArrows?</h1>
<h3>MoreArrows adds a set of special arrows crafted at the Fletching Table.<br>
Each arrow triggers its own effect on impact — from explosions to potion clouds.</h3>

<hr align="center"></hr>

<h1>Crafting</h1>
<h3>Right-click a Fletching Table to open the crafting menu.</h3>
<p>Put the ingredients into the free slots on the left, then click the result slot on the right:</p>
<ul>
    <li>Left / Right click — craft once</li>
    <li>Shift + Left / Right click — craft as many as your materials allow</li>
</ul>
<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/morearrowcraft.gif" width="800px">

<hr align="center"></hr>

<h1>Arrows</h1>

<p>Besides crafting, every arrow can be given via command (provided by <b>EffectiveSpigot</b>):<br>
<code>/egive &lt;player&gt; &lt;arrow&gt; [count]</code> — permission <code>effectivespigot.command.egive</code>.<br>
The give command for each arrow is listed under it.</p>

<h2>Explosive Arrow</h2>
<p>Creates an explosion on impact (blocks are destroyed and set on fire).<br>
Explosion power is configurable.</p>
<ul>
    <li>Recipe: <code>1 Arrow + 1 TNT</code></li>
    <li>Give: <code>/egive &lt;player&gt; morearrows:explosion_arrow</code></li>
</ul>
<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/morearrowsexp.gif" width="800px">

<h2>Water Bucket Arrow</h2>
<p>Places a water source at the point of impact. In the Nether the water evaporates with steam and sound instead.<br>
The empty bucket is returned to you when crafting.</p>
<ul>
    <li>Recipe: <code>1 Arrow + 1 Water Bucket</code> (bucket returned)</li>
    <li>Give: <code>/egive &lt;player&gt; morearrows:water_arrow</code></li>
</ul>
<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/morearrowswater.gif" width="800px">

<h2>Lava Bucket Arrow</h2>
<p>Places a lava source at the point of impact.<br>
The empty bucket is returned to you when crafting.</p>
<ul>
    <li>Recipe: <code>1 Arrow + 1 Lava Bucket</code> (bucket returned)</li>
    <li>Give: <code>/egive &lt;player&gt; morearrows:lava_arrow</code></li>
</ul>
<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/morearrowslava.gif" width="800px">

<h2>Torch Arrow</h2>
<p>Places a torch on the hit surface — a standing torch on the floor or a wall torch on the side of a block.</p>
<ul>
    <li>Recipe: <code>1 Arrow + 1 Torch</code></li>
    <li>Give: <code>/egive &lt;player&gt; morearrows:torch_arrow</code></li>
</ul>
<img src="https://raw.githubusercontent.com/hukm565/MoreArrows/main/assets/morearrowstorch.gif" width="800px">

<h2>Splash Potion Arrow</h2>
<p>Spawns a splash potion on impact, applying the potion's effect in an area.<br>
Carries over the effect of the potion used to craft it.</p>
<ul>
    <li>Recipe: <code>8 Arrows + 1 Splash Potion</code> (makes 8 arrows)</li>
    <li>Give: not available via <code>/egive</code> — the effect comes from the potion used to craft it, so it can only be crafted.</li>
</ul>

<h2>Cloud Arrow</h2>
<p>Spawns a lingering area effect cloud on impact.<br>
Carries over the effect of the lingering potion used to craft it.</p>
<ul>
    <li>Recipe: <code>8 Arrows + 1 Lingering Potion</code> (makes 8 arrows)</li>
    <li>Give: not available via <code>/egive</code> — the effect comes from the potion used to craft it, so it can only be crafted.</li>
</ul>

<h2>Tipped Arrows</h2>
<p>Regular potions can be turned into vanilla tipped arrows, keeping the potion's effect.</p>
<ul>
    <li>Recipe: <code>8 Arrows + 1 Potion</code> (makes 8 arrows)</li>
    <li>Give: vanilla item — not available via <code>/egive</code>; craft it or use the vanilla <code>/give</code>.</li>
</ul>

<hr align="center"></hr>

<h1>Plugin Features</h1>
<ul>
    <li>
        <h2>Localization</h2>
        <p>There are two languages available: Russian and English.<br>
            You can edit one of the language files to rename things or translate everything into your own language.</p>
        <blockquote>
            <h3>⚠️ The language is NOT set in this plugin's config.<br>
            It is selected in the <b>EffectiveSpigot</b> plugin — <code>/plugins/EffectiveSpigot/config.yaml</code> (ru, en...).</h3>
        </blockquote>
    </li>
    <li>
        <h2>Configuration</h2>
        <p>config.yml options:</p>
        <ul>
            <li><code>explosion-arrow-yield</code> — explosion power of the Explosive Arrow (default 2.0)</li>
        </ul>
    </li>
    <li>
        <h2>Resource Pack</h2>
        <p>The plugin ships a server resource pack that adds custom textures for every arrow and the crafting menu.</p>
        <blockquote>
            <h3>✅ Players don't need to download the resource pack manually, and the server admin doesn't need to set it up as a server pack.<br>
            When a player joins and clicks the download confirmation prompt, the pack is downloaded and applied to them automatically.<br>
            Note: the pack is required — if a player declines the download, they won't be able to join the server.<br>
            The plugin's resource pack won't interfere with or override your existing server resource pack if you already have one — they stack together.</h3>
        </blockquote>
    </li>
</ul>

<hr align="center"></hr>

<h1>Versions</h1>
<ul>
    <li>Minimum version: 1.21.4</li>
    <h3>Older versions will not work correctly.</h3>
</ul>
