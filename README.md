# XML schema for the Rechtsinformationen des Bundes

This repo contains the XML-Schema files for the XML-files produced by the Rechtsinformationen des Bundes.

## Getting started

| schema file                                                                                      | namespace                                            | description                                                                       |
| ------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | --------------------------------------------------------------------------------- |
| [schema/ris](schema/ris)                                                                         | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Schema files for all elements and types in the ris namespace                      |
| [schema/adm.xsd](schema/adm.xsd)                                                                 | `http://docs.oasis-open.org/legaldocml/ns/akn/3.0`   | Schema for verwaltungsvorschriften. (You should validate against this one)        |
| [schema/adm-metadata.xsd](schema/adm-metadata.xsd)                                               | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to verwaltungsvorschriften     |
| [schema/caselaw-decision.xsd](schema/caselaw-decision.xsd)                                       | `http://docs.oasis-open.org/legaldocml/ns/akn/3.0`   | Schema for caselaw decisions. (You should validate against this one)              |
| [schema/caselaw-decision-metadata.xsd](schema/caselaw-decision-metadata.xsd)                     | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to caselaw decisions           |
| [schema/caselaw-pending-proceeding.xsd](schema/caselaw-pending-proceeding.xsd)                   | `http://docs.oasis-open.org/legaldocml/ns/akn/3.0`   | Schema for caselaw pending-proceeding. (You should validate against this one)     |
| [schema/caselaw-pending-proceeding-metadata.xsd](schema/caselaw-pending-proceeding-metadata.xsd) | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to caselaw pending-proceedings |
| [schema/literature-sli.xsd](schema/literature-sli.xsd)                                           | `http://docs.oasis-open.org/legaldocml/ns/akn/3.0`   | Schema for SLIs. (You should validate against this one)                           |
| [schema/literature-sli-metadata.xsd](schema/literature-sli-metadata.xsd)                         | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to SLIs                        |
| [schema/literature-uli.xsd](schema/literature-uli.xsd)                                           | `http://docs.oasis-open.org/legaldocml/ns/akn/3.0`   | Schema for ULIs. (You should validate against this one)                           |
| [schema/literature-uli-metadata.xsd](schema/literature-uli-metadata.xsd)                         | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to ULIs                        |
| [schema/literature-uli-metadata.xsd](schema/literature-uli-metadata.xsd)                         | `http://rechtsinformationen.bund.de/schema/ris/0.1`  | Restrictions for the ris namespace that only apply to ULIs                        |
| [schema/norm-\*.xsd](schema)                                                                     | `http://rechtsinformationen.bund.de/schema/norm/0.1` | Schemas for norms (see documentation in [German](schema/README-de.md#normen))     |

## Usage

### Checking the schema against the examples

```bash
xmllint --noout --schema schema/caselaw-decision.xsd samples/caselaw/decision/*.xml
```

### Git Hooks

For the provided Git hooks you will need to install [lefthook](https://github.com/evilmartians/lefthook/blob/master/docs/full_guide.md) (git hook manager), [Node.js](https://nodejs.org/en/download) (for installing the commit linter), and [talisman](https://thoughtworks.github.io/talisman/docs) (secrets scanner):

```bash
brew install lefthook talisman node
lefthook install
```

The following hooks are specified in the `lefthook.yml`:

- `commitlint` - write [conventional commit messages](https://chris.beams.io/posts/git-commit/)

Before pushing, the following checks are additionally ran:

- `secrets-audit` - avoid accidental pushes of [secrets and sensitive information](https://thoughtworks.github.io/talisman/)

### Releasing a new Version

To release a new version you just need to add and push a new git tag like `v${major}.${minor}.${patch}` (e.g. `v0.1.0`).
This automatically starts the pipeline to publish a new maven package to GitHub packages.

## Code-Style

In general, we try to structure our xsd according to the ["Venetian Blind"-Design pattern](https://www.oracle.com/technical-resources/articles/java/design-patterns.html).
