# Ontologien

Dokumentation für Ontologie-Werte die in den Schemas verwendet werden.

Grundsätzlich:

- lowercase
- Umlaute werden ersetzt (`ä` -> `ae`, `ü` -> `ue`, `ö` -> `oe`, `ß` -> `ss`)
- Leerzeichen werden durch `-` ersetzt
- Sonderzeichen (außer `-`) werden entfernt

## Dokumenttyp

Wird in `akn:doc` bzw. `akn:judgment` genutzt um den genauen Dokumenttyp anzugeben.

### Rechtsprechung (Entscheidung)

```
/akn/ontology/concepts/de/bund/documenttypes/rechtsprechung/entscheidung
```

### Rechtsprechung (Anhängiges Verfahren)

```
/akn/ontology/concepts/de/bund/documenttypes/rechtsprechung/anhaengiges-verfahren
```

### unselbstständige Literatur

```
/akn/ontology/concepts/de/bund/documenttypes/literaturnachweis/unselbststaendig
```

### selbstständige Literatur

```
/akn/ontology/concepts/de/bund/documenttypes/literaturnachweis/selbststaendig
```

### Verwaltungsvorschrift

```
/akn/ontology/concepts/de/bund/documenttypes/verwaltungsvorschrift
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

## Rechtsinformationssystem des Bundes

```
/akn/ontology/organizations/de/bund/rechtsinformationssystem-des-bundes
```

Für `source`-Angaben wollen wir auf das Rechtsinformationssystem des Bundes selbst verweisen.

## TODOs

- [ ] Wie gehen wir mit den 3 Vergabekammern um, für die die Gerichts-Ontologie nicht eindeutig ist?
