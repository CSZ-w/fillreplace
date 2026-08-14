# FillReplace · 一键替换填充物

批量替换容器填充物的 Fabric 模组（生电向 / 创造设计向）。
A Fabric mod for batch-replacing container filler items (technical Minecraft / creative design).

[中文](#中文) · [English](#english)

---

## 中文

### 这个模组解决什么问题

设计机器时（尤其是创造模式下），容器里的填充物经常会用**生存模式不好获取的方块**（比如屏障方块、结构空位）来占位。等实装机器时，需要再把这些填充物换成真正要用的物品（比如改名的铁块）——**一个一个手动替换非常麻烦**。

这个模组可以**一键把选区内所有容器里的填充物批量替换**成目标物品。

### 功能

- **燧石选区**：手持燧石，左键点角点 1，右键点角点 2，显示绿色框
- **精确匹配**：源物品需要 ID + 组件/NBT（含命名）完全一致才替换，避免误伤
- **仅创造模式可用**：防止在生存模式下刷物品
- **保留原数量**：替换后保留物品数量，并继承目标物品的命名 NBT
- 支持 Minecraft **1.21.0 ~ 26.1.2**

### 安装

1. 安装 [Fabric Loader](https://fabricmc.net/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)
2. 把 `fillreplace-0.1.0.jar` 放进 `.minecraft/mods/` 文件夹

### 使用

1. **选区**：手持燧石，左键点一个角，右键点对角（会显示绿色框）
2. **放物品**：副手（左手）放源填充物（如屏障），主手（右手）放目标填充物（如改名铁块）
3. **执行**：输入 `/fillreplace`

替换后，选区内所有容器里「与源物品完全一致（含命名）」的填充物，都会被批量替换为目标物品。

### 为什么只有创造模式

替换是「凭空」完成的：服务器直接改写容器内的物品，不消耗目标物品、也不返还源物品。如果允许生存模式使用，玩家就可以用 1 个目标物品无限复制，属于刷物品漏洞。所以本模组强制限定创造模式。

### 依赖

- Fabric API

### 许可证

MIT

### 作者

chen_ermao

---

## English

### What problem does this mod solve

When designing machines (especially in creative mode), container filler items are often **blocks that are hard to obtain in survival** (such as barrier blocks or structure voids) used as placeholders. When actually building the machine, you need to replace these fillers with the real items you want (such as renamed iron blocks) — **replacing them one by one is very tedious**.

This mod lets you **batch-replace the filler items in every container inside a selected region** with your target item, in one command.

### Features

- **Flint selection wand**: hold flint, left-click for corner 1, right-click for corner 2 (a green box is drawn)
- **Exact match**: the source item must match by ID + components/NBT (including its custom name) exactly, to avoid accidental replacements
- **Creative mode only**: prevents item duplication in survival
- **Preserves stack count**: keeps the original amount and inherits the target item's name/NBT
- Supports Minecraft **1.21.0 ~ 26.1.2**

### Installation

1. Install [Fabric Loader](https://fabricmc.net/) and [Fabric API](https://modrinth.com/mod/fabric-api)
2. Put `fillreplace-0.1.0.jar` into the `.minecraft/mods/` folder

### Usage

1. **Select**: hold flint, left-click one corner, right-click the opposite corner (a green box is drawn)
2. **Place items**: put the source filler in your offhand (left hand, e.g. a barrier), and the target filler in your main hand (right hand, e.g. a renamed iron block)
3. **Run**: type `/fillreplace`

After running, every filler item in the selected region's containers that **matches the source item exactly (including its name)** is batch-replaced with the target item.

### Why creative mode only

The replacement happens "out of thin air": the server rewrites items inside containers directly, without consuming the target items or returning the source items. If survival players could use it, they could turn 1 target item into unlimited copies — an item-duplication exploit. That's why this mod is restricted to creative mode.

### Dependencies

- Fabric API

### License

MIT

### Author

chen_ermao
