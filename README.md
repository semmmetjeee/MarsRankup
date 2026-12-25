# MarsRankup

Configurable Paper rankup plugin with Vault economy, Minecraft playtime, PlaceholderAPI, YAML GUIs and NuVotifier vote tracking.

## BoxSMP defaults

The default resources are configured for BoxSMP with 10 sequential ranks. Money is checked through Vault, playtime through the player's Minecraft playtime statistic, and cumulative votes are recorded from NuVotifier's Bukkit vote event. Rank requirements are defined in `src/main/resources/ranks.yml`.

Each rank supports `rank-tag` and `votes-required`. PlaceholderAPI placeholders include:

- `%marsrankup_ranktag%` — tag configured on the player's current rank (empty when not configured).
- `%marsrankup_votes%` — player's cumulative votes.
- `%marsrankup_requirement_votes_<rank>%` — current/required vote progress with requirement status color.
- Existing rank, next-rank, claim and money/playtime requirement placeholders remain available.

NuVotifier is a soft dependency at runtime and a provided API dependency at build time. Install NuVotifier on the Paper server and ensure it receives the vote packets from your voting sites. Each delivered vote increments that Minecraft username's stored total in `playerdata.yml`.

## Requirements

- Paper 1.21.x
- Java 21
- PlaceholderAPI (for placeholders)
- Vault + economy provider (for money requirements)
- NuVotifier (for vote requirements)
- Valid Mars Development license for product `mars-rankup`

## License setup

Do not commit a real license key. On first startup, MarsRankup creates `plugins/MarsRankup/license.yml`. Put your key in that server-local file:

```yaml
license-key: "PASTE-YOUR-KEY-HERE"
```

An example file is included as `src/main/resources/license.yml.example`.

## Build

```bash
mvn -B -ntp clean package
```

The jar is created at `target/MarsRankup-1.2.0.jar`.

## Commands

```text
/rankup
/rankup claim [rank]
/rankup open [gui]
/rankup info
/rankup reload
/rankup set <player> <rank>
/rankup reset <player>
```

Admin permission: `marsrankup.admin`.

## Rewards and customization

Reward commands are configured per rank in `ranks.yml`. Rank cosmetics are granted with LuckPerms permission commands in the default BoxSMP setup. Adjust those permission nodes if your cosmetics plugin uses different nodes. The rank menu is `guis/ranks.yml`.
