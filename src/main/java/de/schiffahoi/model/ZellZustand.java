package de.schiffahoi.model;

/**
 * Mögliche Zustände einer einzelnen Zelle auf dem Spielfeld.
 *
 * WASSER  - noch nicht beschossen, keine Info
 * SCHIFF  - hier liegt ein Schiff (aber noch nicht getroffen)
 * HIT     - ein Schuss hat Wasser getroffen? nein: Treffer auf Schiff
 * MISS    - Schuss ging daneben (Wasser)
 * BRENNT  - Schiff wurde getroffen, ist aber noch nicht versenkt
 * SUNK    - Schiff ist vollständig versenkt
 */
public enum ZellZustand {
    WASSER,
    SCHIFF,
    HIT,
    MISS,
    BRENNT,
    SUNK
}
