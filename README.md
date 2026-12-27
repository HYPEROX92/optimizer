# HXPerf (Paper 26.3, Java 25)

A standalone plugin to get more out of the CPU and RAM you already have, without ever
force-generating or force-loading anything, so it never fights the main thread.

## What it does
- **Auto view distance**: drops view/simulation distance while the server is struggling
  (tick time above `mspt-trigger`), restores it once recovered (`mspt-recover`). This is
  the single biggest lever on a slow server, done automatically instead of by hand.
- **Item merging**: folds nearby identical dropped items into fewer entities every few
  seconds, since each separate item is an entity the server ticks and sends to every client.
- **Despawn warning**: tells nearby players shortly before vanilla's normal 5-minute
  item despawn, so nothing is lost to the change above feeling sudden.
- **Mob cap per chunk**: stops automatic farms from piling up hundreds of mobs in one chunk.
- **Idle chunk unload**: lets generated chunks nobody is near unload sooner.
- **/health**: TPS, tick time, memory, loaded chunks, entity count, in one command.

## Build
Upload this folder (with `.github`) to a GitHub repo, open Actions, run "build",
download the HXPerf artifact from that run.

## Config
All of it is adjustable or can be turned off in `config.yml`. Safe starting point is the
defaults; tighten `mspt-trigger`/loosen `normal-view-distance` to taste.

## Works alongside SmpCore
This is a separate plugin. It doesn't touch RTP, homes, combat, or anything SmpCore does.
