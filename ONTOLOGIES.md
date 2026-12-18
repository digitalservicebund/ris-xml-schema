# Ontologien

Dokumentation für Ontologie-Werte die in den Schemas verwendet werden.

Grundsätzlich:

- Es werden nur Kleinbuchstaben verwendet
- Umlaute werden ersetzt (`ä` -> `ae`, `ü` -> `ue`, `ö` -> `oe`, `ß` -> `ss`)
- Leerzeichen werden durch `-` ersetzt
- Sonderzeichen (außer `-`) werden entfernt

## Dokumentart

Wird in `akn:doc` bzw. `akn:judgment` genutzt um die genaue Dokumentart anzugeben.

### Rechtsprechung (Entscheidung)

```
/akn/ontology/concepts/de/bund/dokumentarten/rechtsprechung/entscheidung
```

### Rechtsprechung (Anhängiges Verfahren)

```
/akn/ontology/concepts/de/bund/dokumentarten/rechtsprechung/anhaengiges-verfahren
```

### Unselbstständige Literaturnachweise

```
/akn/ontology/concepts/de/bund/dokumentarten/literaturnachweis/unselbststaendig
```

### Selbstständige Literaturnachweise

```
/akn/ontology/concepts/de/bund/dokumentarten/literaturnachweis/selbststaendig
```

### Verwaltungsvorschrift

```
/akn/ontology/concepts/de/bund/dokumentarten/verwaltungsvorschrift
```

## Gericht

Grundsätzlich

```
/akn/ontology/organizations/de/bund/gerichte/{typ}-{ort}
```

Bundesgerichte

```
/akn/ontology/organizations/de/bund/gerichte/{typ}
```

### Beispiele

- VG Aachen: `/akn/ontology/organizations/de/bund/gerichte/vg-aachen`
- AG Neustadt (Rübenberge): `/akn/ontology/organizations/de/bund/gerichte/ag-neustadt-ruebenberge`
- BVerfG: `/akn/ontology/organizations/de/bund/gerichte/bverfg`

## Dokumentation-Stellen

```
/akn/ontology/organizations/de/bund/dokumentationsstellen/{abkürzung}
```

### Beispiele

- BVerfG: `/akn/ontology/organizations/de/bund/dokumentationsstellen/bverwg`

## Normgeber

```
/akn/ontology/organizations/de/bund/normgeber/{abkürzung oder langbezeichnung, falls abkürzung fehlt}
```

### Beispiele

- BMJV: `/akn/ontology/organizations/de/bund/normgeber/bmjv`
- Bundesministerium der Justiz und für Verbraucherschutz:
  `/akn/ontology/organizations/de/bund/normgeber/bundesministerium-der-justiz-und-fuer-verbraucherschutz`

## Rechtsinformationen des Bundes

```
/akn/ontology/organizations/de/bund/rechtsinformationen-des-bundes
```

Für `source`-Angaben wollen wir auf die Rechtsinformationen des Bundes selbst verweisen. Die zugehörige
`akn:TLCOrganization` hat die `eId` `rechtsinformationen-des-bundes`, referenziert wird sie über
`#rechtsinformationen-des-bundes`.

## TODOs

- [ ] Wie gehen wir mit den 3 Vergabekammern um, für die die Gerichts-Ontologie nicht eindeutig ist?
