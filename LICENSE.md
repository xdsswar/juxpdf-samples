# jux-pdf License

Copyright 2026 XTREME SOFTWARE SOLUTIONS. All rights reserved.

jux-pdf is proprietary software, the property of XTREME SOFTWARE SOLUTIONS. It is distributed in binary
form under one of two licences.

---

## Personal: free

**For one individual, for personal, non-commercial use.** Learning, hobby projects, personal tools, and
free projects you publish yourself are covered. The full SDK is included.

It does not cover a company or any other organisation, of any size, including a sole trader's business.
It also does not cover anything you earn money from: selling an app, running a paid service, ads, or
client and freelance work. If your own hobby project becomes commercial, you have 30 days to move to a
commercial licence. Commercial use without one is unlicensed, and the fees that would have applied are
owed from the day it began.

People who receive a free project from you may use it for their own personal, non-commercial purposes.
An organisation that wants to use it needs a commercial licence.

**Evaluation.** A company may evaluate jux-pdf free for 30 days, once, on non-production systems, to
decide whether to buy.

Full terms: `legal/LICENSE-PERSONAL.md`

## Commercial: paid

**Required for every company and organisation, and for any commercial use.** It is an annual
subscription, priced per developer seat, in three tiers. You choose the tier; none is restricted by
company size or revenue:

| Tier | Support |
|---|---|
| Indie | community |
| Pro | email |
| Enterprise | per contract, SLA available |

Every tier grants the same rights in the software. No tier includes the source code; jux-pdf ships as
binaries only. Prices are set in the order.

- **The library contains no licence key, no activation and no phone-home**, and never will. Nothing in it
  checks whether you have paid.
- **Anything you ship while your subscription is current stays licensed forever**, and so do your end
  users, whether or not you renew. Letting a subscription lapse never forces you to pull a release or
  stop selling what you built. Only termination for an uncured breach does, and even then your end users
  keep their rights.
- **The subscription buys development.** If it lapses, you may keep selling, running and supporting what
  you have, but you may not ship a new build against jux-pdf, including a bug fix, until you renew.
  Renewing restores everything, including for applications built before the gap.

Full terms: `legal/LICENSE-COMMERCIAL.md`. Commercial licences are issued by XTREME SOFTWARE SOLUTIONS:
write to **contact@xssit.com**.

## Under both licences

- **The software is provided as is, with no warranty**, and the licensor's liability is excluded or capped
  as far as the law allows. You are responsible for how you use it and for checking its output.
  Redaction, signatures, encryption, conformance checks, OCR and conversion are tools, not guarantees.
- **Using it outside the licence is copyright infringement**, not only a breach of contract. That the
  library contains no licence key does not make a use licensed.
- Both licences are governed by the laws of the State of Florida, USA.

This page is a summary for convenience. Where it differs from the licence texts, the licence texts
prevail.

---

## Third-party attribution: applies under BOTH licences

jux-pdf is a hand-written Java port of pdfium and its dependencies, and is therefore a **derivative
work**. The upstream licences require their copyright notices to be retained in all distributions and
reproduced in accompanying documentation.

**No licence of ours can waive this**, because those rights belong to Google, Foxit, the FreeType Project
and the other upstream authors, and were never ours to sell.

Each jar carries its own notice file, `META-INF/NOTICE`, written for what that jar contains. Ship it,
unmodified, with every distribution. The sources of those files are:

| Jar | Notice file |
|---|---|
| `jux-pdf`, `jux-pdf-ocr`, `jux-pdf-word`, `jux-pdf-excel` | `legal/NOTICE` |
| `jux-freetype` | `legal/freetype/NOTICE` |
| `jux-imgcodecs` | `legal/imgcodecs/NOTICE` |
| `jux-harfbuzz` | `legal/harfbuzz/NOTICE` |
| `jux-svg` | `legal/svg/NOTICE` |
| `jux-pdf-html` | `legal/html/NOTICE` |

### No source code is distributed

jux-pdf is distributed as binaries only. XTREME SOFTWARE SOLUTIONS does not distribute or provide its
source code, under either licence, on request or otherwise.

The components below are used under permissive licences, which require their notices to be kept:

| Component | Licence | In |
|---|---|---|
| pdfium | BSD-3-Clause + Apache-2.0 | jux-pdf, jux-freetype, jux-imgcodecs |
| FreeType | FTL (or GPLv2); we use the FTL | jux-freetype, jux-pdf |
| AGG 2.3 | Permissive (notice retention), as vendored and patched by pdfium | jux-pdf |
| OpenJPEG | BSD-2-Clause | jux-imgcodecs |
| libjpeg-turbo / IJG | IJG licence, BSD-3-Clause | jux-imgcodecs |
| libwebp, libavif, libyuv, dav1d, libaom | BSD-style, with the WebM and AOM patent grants | jux-imgcodecs |
| Brotli | MIT | jux-freetype, jux-imgcodecs |
| Adobe CMap Resources and Core 14 AFM metrics | BSD-3-Clause; Adobe's AFM terms | jux-pdf |
| sRGB2014.icc, GRACoL2006 profile | their owners' redistribution terms | jux-pdf, jux-imgcodecs |
| ZXing (barcodes) | Apache-2.0 | jux-pdf |
| HarfBuzz | Old MIT | jux-harfbuzz |
| Unicode Character Database | Unicode License v3 | jux-harfbuzz, jux-svg |
| LunaSVG, PlutoVG | MIT | jux-svg |

zlib, libpng, lcms2 and libtiff are pdfium dependencies that jux-pdf neither ports nor ships.

### Components under other licences

Two optional modules contain code under licences that are not permissive. Those files keep their upstream
notices, listed in each jar's `NOTICE`:

| Module | Code | Licence |
|---|---|---|
| `jux-pdf-html` | Blink files derived from WebKit and KHTML (363 files) | GNU Library General Public License v2 or later |
| `jux-pdf-html` | Chromium's URL parser, derived from Mozilla's `nsURLParsers.cc` | MPL 1.1, GPL 2 or LGPL 2.1, at the recipient's choice |
| `jux-pdf-js` | A modified fork of Mozilla Rhino | Mozilla Public License 2.0 |

Nothing in the Personal or Commercial licence restricts or alters the rights those upstream licences grant
in those files. The rest of `jux-pdf-html` (Chromium's BSD-licensed code, ICU, Skia and the other
components in `legal/html/NOTICE`) is permissive, as is everything in the other jars.

---

## Licence files

| File | Contents |
|---|---|
| `legal/LICENSE-PERSONAL.md` | The free Personal Licence |
| `legal/LICENSE-COMMERCIAL.md` | The Commercial Licence Agreement |
| `legal/NOTICE` | Upstream attribution for the core jars, required under **both** licences |
| `legal/<module>/NOTICE` | The same, for each standalone library and for `jux-pdf-html` |
| `legal/LICENSE-RHINO.txt`, `legal/NOTICE-rhino.txt` | Mozilla's licence and notice for the Rhino fork in `jux-pdf-js` |
| `legal/CLA.md` | The contributor licence agreement, for anyone who writes code for the project |

`NOTICE`, `LICENSE.md` and `legal/LICENSE-PERSONAL.md` are packaged inside the distributed jars, so a
recipient who has the artifact and nothing else still has the terms. `legal/LICENSE-COMMERCIAL.md`
deliberately does not ship: it is an agreement between us and one licensee, and a licensee's own
customers receiving it inside an application would be misled about what binds them.
