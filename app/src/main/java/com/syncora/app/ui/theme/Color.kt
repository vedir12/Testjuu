package com.syncora.app.ui.theme

import androidx.compose.ui.graphics.Color

// Syncora Unified Design System Palette (DESIGN.md — Apple TV x Linear x Unslop)
// OLED theater obsidian ladder + warm ivory primary + anamorphic amber-coral accent.
// High-contrast comfort across Phone, Foldable, Tablet, and Android TV.
val CarbonVoid = Color(0xFF050608)
val ObsidianBg = Color(0xFF08090B)           // Unified canvas
val GraphiteSurface = Color(0xFF101216)      // Level 1 matte card/panel surface
val SlateSurfaceElevated = Color(0xFF171A20) // Level 2 elevated surface
val SlateSurfaceHigh = Color(0xFF1F232B)     // Hover/active surface
val HairlineBorder = Color(0x29F5F2EB)       // 16% quiet strong hairline
val HairlineBorderSubtle = Color(0x14F5F2EB) // 8% quiet hairline divider

// Primary Action — Warm Ivory (dark) / Deep Graphite (light) (>14:1 contrast)
val PrimaryIvory = Color(0xFFF5F2EB)
val OnPrimaryIvory = Color(0xFF08090B)
val PrimaryIvoryContainer = Color(0xFF242830)

// Brand Accent — Anamorphic Amber-Coral (legacy names preserved for callers)
val OpticalCyan = Color(0xFFE8603C)
val OpticalCyanDim = Color(0xFFF2724F)
val OpticalCyanContainer = Color(0xFF2E1A16)
val OnOpticalCyan = Color(0xFF140906)

// Unified Brand Tokens (kept aliases for existing callers)
val SyncoraAqua = Color(0xFFE8603C)
val SyncoraLavender = Color(0xFFF5F2EB)
val SyncoraOrchid = Color(0xFFE5A43B)

// Secondary Signal Mint (strictly synced / speaking / live)
val LockEmerald = Color(0xFF34C98E)
val LockEmeraldContainer = Color(0xFF11261E)
val OnLockEmerald = Color(0xFF081A12)

// Warning Warm Amber (drift / adjusting / ducking)
val DriftAmber = Color(0xFFE5A43B)
val DriftAmberContainer = Color(0xFF2B2112)

// Destructive / Live Record Soft Crimson
val SignalCrimson = Color(0xFFE05252)
val SignalCrimsonContainer = Color(0xFF2E1717)

// Warm Ivory Inks (3 roles only)
val InkPrimary = Color(0xFFF4F2EE)
val InkSecondary = Color(0xFFB0B3BA)
val InkMuted = Color(0xFF838893)
val InkDisabled = Color(0xFF565B66)

// Clean Warm Paper Light Mode
val LabPaper = Color(0xFFF6F6F4)
val LabSurface = Color(0xFFFFFFFF)
val LabSurfaceHigh = Color(0xFFECECE8)
val LabBorder = Color(0xFFDADAD2)
val LabCyan = Color(0xFFC84326)
val LabLink = Color(0xFF16794F)
val LabInk = Color(0xFF141517)
val LabInkSecondary = Color(0xFF52565E)

// Translucent Glass tokens (reserved strictly for floating chrome & sheets)
val GlassDarkSurface = Color(0xE0121417)
val GlassDarkElevated = Color(0xEC181B20)
val GlassLightSurface = Color(0xEBFFFFFF)
val GlassLightElevated = Color(0xF2F6F6F4)
val GlassSpecularTop = Color(0x1FF4F2EE)
val GlassSpecularBottom = Color(0x08F4F2EE)
val DiscordGreen = Color(0xFF2EC282)
val DiscordGreenGlow = Color(0xFF5BD4A0)
