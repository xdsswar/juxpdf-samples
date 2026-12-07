# jux-pdf: Commercial Licence Agreement

**Version 2.0**

Copyright 2026 XTREME SOFTWARE SOLUTIONS. All rights reserved.

jux-pdf is the property of XTREME SOFTWARE SOLUTIONS.

This Agreement governs commercial use of jux-pdf (the "Software"). **Every company and other
organisation that uses the Software needs it, whatever its size**, and so does any individual who earns
money from what they build with it.

The only free uses are personal, non-commercial use by one individual acting for themselves, and
time-limited evaluation by an organisation, both under the Personal Licence in `LICENSE-PERSONAL.md` (in
this folder). That licence requires no agreement with us and no payment.

**How this Agreement is formed.** The Licensee accepts this Agreement by signing or accepting an Order, by
paying an invoice, or by using the Software beyond what the Personal Licence permits. Whichever comes
first binds the Licensee. A person who accepts on behalf of an organisation confirms that they have
authority to bind it.

**Order of precedence.** If this Agreement and an Order conflict, this Agreement prevails, unless the
Order expressly states that it overrides a named Section of this Agreement and is signed by the
Licensor.

---

## 1. Definitions

**"Licensor"**: XTREME SOFTWARE SOLUTIONS, the owner of the Software.

**"Licensee"**, **"You"**: the individual or legal entity named in the applicable Order, **and that
entity alone**. Rights under this Agreement do not extend to a parent company, subsidiary, sister
company or other affiliate of the Licensee, in any territory, unless that entity is named in the Order
or added by a written enterprise addendum. A group of companies is not one Licensee because it shares
a name, a group structure or a source repository.

**"Software"**: jux-pdf in binary form, together with any documentation supplied with it. It never
includes the source code (Section 2.4).

**"Tier"**: the edition named in the Order: Indie, Pro or Enterprise, as described in Section 2.3.

**"Order"**: the invoice, quotation or order form issued by the Licensor that identifies the
Licensee, the Tier, the Subscription Period, the number of Seats and the fee.

**"Application"**: a product or service developed by the Licensee that incorporates the Software.

**"Seat"**: one **named natural person** who writes or modifies code that calls the Software's API.
People who merely use an Application, and machines on which an Application runs, are not Seats.

**A Seat is a person, not a login, an account, a machine or an environment.** Where several individuals
work through a single shared credential, a shared development container or image, a hosted or
cloud-based development environment, a remote desktop, a jump host, or any other shared or virtual
identity, **each individual needs a Seat**, however many identities the commit history or the build
logs happen to show.

Automation does not reduce the count either: where a shared build system compiles the work, the Seats
are the people who wrote the code, not the machine that built it.

**"Subscription Period"**: the period stated in the Order, being twelve (12) months unless the Order
says otherwise.

**"Covered Version"**: any release of the Software made available by the Licensor at any time during
a Subscription Period for which the fee has been paid.

Where this Agreement says "including", it means "including without limitation".

---

## 2. Grant of licence

Subject to, and **only on condition of**, payment of the fee and compliance with this Agreement, the
Licensor grants the Licensee a **non-exclusive, non-transferable, worldwide** licence to:

1. use and copy the Software for the purpose of developing an Application;
2. incorporate the Software, in the binary form the Licensor supplied, into an Application; and
3. distribute the Software **as an integral part of an Application**, in binary form, to the
   Licensee's end users and customers.

The Licensee is **not** required to publish the source of an Application, to offer source to anyone who
uses it, or to disclose that the Application uses the Software beyond shipping `NOTICE` (Section 5).
The Licensee may not modify the Software.

**The scope is a condition, not a promise.** The licence exists only within the limits of this
Agreement and the Order. A use outside them, such as more Seats than were paid for, development after a
lapse, or redistribution that Section 4 forbids, is not licensed at all. It is therefore an
infringement of the Licensor's copyright, and not only a breach of contract.

The licence is granted **per Seat**. The number of Seats is stated in the Order.

**Seats are named, not floating.** A Seat belongs to one identified person for the Subscription Period.
It may be **permanently** reassigned when that person stops working on Applications containing the
Software (they leave, or change role), and the Seat then belongs to their replacement for the rest of
the period.

It may **not** be rotated, time-shared, scheduled or pooled. Thirty developers taking turns on five
Seats is thirty Seats, not five: **anyone who writes or modifies code calling the Software at any point
during a Subscription Period needs a Seat for that period.** The count is of people over the period,
not of people at an instant.

A Seat may be held by a contractor, consultant or agency working for the Licensee. It may be used
**only for Applications of the Licensee**. A contractor who holds a Seat under this Agreement may not
use the Software on work for any other client, on its own products, or on anything else, and must stop
using it under this Agreement when its engagement with the Licensee ends. Seats travel with the work,
not with the person.

There is no limit on the number of end users of an Application, on the number of machines or servers
it runs on, on the number of documents it processes, or on the number of distinct Applications the
Licensee builds, unless the Order says otherwise.

### 2.0 End users of an Application

So that Section 2(3) means anything, the Licensee may pass on to each recipient of an Application the
right to use the copy of the Software embedded in it, for as long as they use that Application. This
right is limited to that use: it does not let a recipient extract the Software, use it separately,
build against it, or pass it on except as part of the Application.

A recipient needs no agreement with the Licensor and owes no fee. This is the only sublicensing this
Agreement permits, and Section 4(1) forbids every other kind.

**What the Licensee's own terms must say.** The Licensee shall distribute each Application under terms
of its own that, as they concern the Software, are at least as protective of the Licensor as the
following. Those terms shall:

1. disclaim, on the Licensor's behalf, every warranty, and exclude the Licensor's liability to the
   recipient, to the extent law allows;
2. forbid the recipient to extract the Software, use it separately, or reverse engineer it, except as
   law allows despite such a term; and
3. preserve the `NOTICE` obligation in Section 5.

The Licensee shall make **no** warranty, representation or promise about the Software on the
Licensor's behalf. Any warranty, support commitment or service level the Licensee gives its customers
is the Licensee's alone. The Licensor is an intended third-party beneficiary of the terms in points 1
and 2, and may enforce them directly.

Without this, every end user of every Application would hold an unlicensed copy of the Software, and
the Licensee's customers would be exposed for using what they bought. That is the precise outcome a
commercial licence exists to prevent, so it is stated here rather than left to be inferred from
Section 2(3).

### 2.1 No licence key, and no phone-home

**The Software contains no licence key, no activation, no usage metering and no network callback of
any kind, and it never will.** Nothing in it checks, enforces or reports on this Agreement. It behaves
identically whether or not a fee has been paid.

This is a deliberate product decision and not an oversight. Software that phones home cannot be run in
an air-gapped environment, adds a dependency that can fail at the worst moment, and makes the vendor a
party to every deployment decision the Licensee makes. The Licensor would rather be paid by people who
choose to.

Compliance is therefore a matter of good faith, supported by Section 8. **That the Software does not
stop a use is not permission for it.** Whether a use is licensed is decided by this Agreement and the
Order alone.

### 2.2 The Seat count cannot be engineered away

The Seat requirement is not avoided by putting something in between. Where the Licensee builds an
internal service, gateway, wrapper, plugin host, command-line tool or bridge **whose primary purpose is
to make the Software's PDF capability available to the Licensee's other developers**, the developers
who write code against that interface need Seats as if they had called the Software directly.

The form of the interface is irrelevant, and so is the language on either side of it: a method call, an
HTTP endpoint, a message queue, a subprocess invoked from a shell, a native executable, or a binding
for another language are all the same thing for this purpose.

This is the same rule as Section 4(1), turned inward: what may not be re-exposed to third-party
developers may not be re-exposed to one's own on a single Seat either.

**What this does not mean.** An Application that happens to contain the Software, and which people use
through a user interface (designing templates, filling forms, choosing layouts, generating documents
) is an Application, and its users are end users, however many of them there are and however much
control the interface gives them. This clause is about a **developer-facing** interface standing in for
the API, not about a product being useful.

More generally, indirection introduced **for the purpose of** reducing the Seat count does not reduce
it. The test is purpose, not mechanism.

### 2.3 Tiers

The Licensee chooses its Tier, and the Order records the choice:

| Tier | Support |
|---|---|
| **Indie** | community resources only |
| **Pro** | email, on a reasonable-efforts basis |
| **Enterprise** | as stated in the Order, which may include a service-level agreement |

**Every Tier grants the same rights in the Software.** The Tiers differ in fee and support, and in
nothing else. No Tier includes the source code (Section 2.4), and no Tier is restricted by the
Licensee's size or revenue. Fees are set out in the Order.

The Licensee may change Tier at any renewal, and may move up at any time by paying the difference in fee
pro rata for the rest of the Subscription Period.

### 2.4 No source code

The Software is licensed in binary form only. Its source code is confidential, and it is not licensed,
disclosed or made available to any Licensee, under any Tier, Order or other arrangement, including
escrow. No Order, addendum or other document can grant access to it, and any term that appears to is of
no effect.

---

## 3. Term, renewal, and what happens if you stop paying

**This is a subscription. It is not a perpetual licence, and it must be renewed.**

The line is drawn at **development**, not at distribution. Shipping what you have already built is
paid for. Building more is what a current subscription is for.

### 3.1 Term

This Agreement takes effect when the fee for the first Subscription Period is paid, and continues for
that Subscription Period. It renews for a further Subscription Period each time the Licensee pays the
then-current fee. Renewal is not automatic, and neither party is obliged to renew.

### 3.2 What lapsing does **not** take away

If the Licensee does not renew, three things survive, permanently:

1. **Applications already built stay licensed.** The Licensee may go on distributing, selling,
   deploying, running and supporting any Application it built while the subscription was current, in
   the form that Application had when the subscription ended, for as long as it wishes. Lapsing does
   not require the Licensee to withdraw a release, remove the Software from anything, stop selling,
   or destroy any copy.

2. **Internal copies may be kept.** The Licensee may retain the Covered Versions it holds, and the
   source of its own Applications, for archival, audit, security-review and support purposes.

3. **End users are never affected.** Anyone using an Application that incorporates the Software may
   keep using it indefinitely. They need no agreement with the Licensor, owe no fee, and are not
   parties to this Agreement. Nothing the Licensee does or fails to do (including non-renewal, and
   including termination under Section 9) takes their rights away.

### 3.3 What lapsing does take away: development

When a subscription lapses, the Licensee shall stop using the Software **to develop**. Specifically, it
may no longer:

1. incorporate the Software into any Application it did not already ship;
2. build, compile or release a **new or changed version** of an existing Application against the
   Software; or
3. modify the Software itself, including changing how it behaves at runtime by instrumentation,
   bytecode rewriting or class redefinition. Patching the Software in memory is still patching it,
   whether or not the file on disk is touched.

   **Observing it is not modifying it.** Profilers, application performance monitoring, tracing,
   coverage and security tooling attach to everything in a process by design, and none of that is
   prohibited at any time. The distinction is whether the Software is being *watched* or *changed*.

The Licensee also gains no rights to any release of the Software made available **after** the last
paid Subscription Period ended.

**Rebuilding the same thing is not development.** Recompiling, repackaging, re-signing or redeploying
an Application **without changing it** (as happens with container image rebuilds, pipelines that build
from source on every deployment, reproducible-build verification, or moving to new infrastructure) is
permitted, and remains permitted after a lapse. What Section 3.3 prohibits is shipping something
*different*, not running a compiler.

**The test is whether what you ship changed, not whether the PDF code changed.** Producing a materially
different Application (by migrating it to a different language version or runtime, upgrading the
frameworks around it, or refactoring its architecture) is a new version under Section 3.3(2) even if
not one line of the code that calls the Software was touched. A lapsed Licensee may keep shipping what
it has; it may not re-platform it and ship that.

Equally, designing or maintaining an architecture whose purpose is to load the Software at runtime so
that development can continue without a subscription is development, whatever the mechanism.

**Said plainly, because it is the point of the subscription and should not be a surprise:** a Licensee
whose subscription has lapsed may keep selling and running what it has, but cannot ship a new build of
it (including a bug fix or a security patch) until it renews. Renewal is what buys the right to keep
developing.

Renewing after a lapse restores the rights in Section 2 in full, including for Applications built
before the gap.

### 3.4 Attribution does not lapse, ever

Section 5 applies to every copy of the Software the Licensee holds or has distributed, during the
subscription and after it, without limit of time. It is the one obligation that is not part of what a
fee buys, because it was never the Licensor's to sell.

### 3.5 Fees and payment

1. **In advance.** Fees are payable in advance for each Subscription Period, by the date the Order or
   invoice states, or within thirty (30) days of the invoice if it states none.
2. **No payment, no licence.** Rights under this Agreement arise only when the fee is received in full.
   If a payment is reversed, charged back or not honoured, no licence exists for the period it was meant
   to cover, and any use in that period is unlicensed.
3. **Non-refundable.** Fees are non-refundable and non-cancellable, in whole and in part, including for
   unused Seats, a Tier the Licensee no longer wants, or early termination, unless the Licensor agrees
   otherwise in writing or the law requires a refund.
4. **Taxes.** Fees exclude taxes. The Licensee shall pay every sales, use, value-added, goods-and-services,
   withholding and similar tax on them, other than tax on the Licensor's income. If the law requires a
   withholding, the Licensee shall increase the payment so that the Licensor receives the full fee.
5. **No set-off.** Fees are payable in full without set-off, counterclaim or deduction.
6. **Late payment.** Overdue amounts bear interest at one and a half per cent (1.5%) per month, or the
   highest rate the law allows, whichever is lower, from the due date until paid. The Licensee shall
   also reimburse the Licensor's reasonable costs of collection, including legal fees.
7. **Seats added mid-period** are charged pro rata for the rest of the Subscription Period.

---

## 4. Restrictions

The Licensee shall not:

0. decompile, disassemble or otherwise reverse engineer the Software, or attempt to derive its source
   code, except to the extent applicable law expressly permits this despite this restriction. This restriction does not apply to the Mozilla Rhino files described in
   Section 5, to the extent the Mozilla Public License 2.0 grants rights in them;
1. distribute, sell, sublicense, rent or lend the Software **on its own**, or as part of any product
   whose principal value is the Software itself, including any library, SDK, framework, component or
   developer tool intended to let a third party build PDF functionality. The single exception is the
   end-user right described in Section 2.0;
2. remove, alter, obscure or tamper with any copyright, licence, trademark or attribution notice in
   the Software, including the per-file notices in its source and the `NOTICE` file;
3. distribute the Software under terms that purport to grant rights beyond those granted here; or
4. use the Licensor's name, logo or trademarks to endorse or promote an Application without prior
   written permission;
5. offer the Software's PDF capability to third parties as a hosted, network or API service whose
   principal value is that capability. A product that does more and uses the Software to do it is an
   Application;
6. use the Software to build a product that competes with it, or use the Software or its documentation
   to train a machine-learning model to reproduce it; or
7. use the Software in breach of applicable export-control or sanctions law, or for the benefit of a
   person or country subject to such sanctions.

For clarity: an Application that *uses* the Software to produce or process PDFs is permitted. A
product that *re-exposes* the Software's capabilities to other developers is not, and requires a
separate redistribution agreement.

Two tests, either of which indicates a product needing that separate agreement: whether the **intended
user is a developer**, and whether the **interface offered is a PDF programming interface**. A product
whose users are not developers is an Application, no matter how much layout control its interface
gives them.

**Work done by others, for the Licensee.** The Licensee is responsible for the licensing status of any
code or component delivered to it by a contractor, agency or other third party and incorporated into
its Applications. Commissioning work does not move the obligation: an Application the Licensee owns,
deploys or distributes that contains the Software must be covered by the Licensee's own Seats,
whoever wrote it.

---

## 5. Third-party attribution: not waivable, and not ours to waive

The Software is a derivative work: it is a hand-written port of pdfium and its dependencies. The
upstream licences require their copyright notices to be retained in every distribution, in source and
in binary form.

**This Agreement does not, and cannot, waive that requirement.** The Licensor's rights extend to the
Licensor's own work. They do not extend to the rights of Google, Foxit, the FreeType Project, Adobe,
or the other upstream authors listed in `NOTICE`, and the Licensor cannot sell what it does not own.

The Licensee shall, with every copy of an Application that incorporates the Software:

1. distribute the file `NOTICE` unmodified, and
2. reproduce its contents in any documentation accompanying a binary distribution.

`NOTICE` contains both the upstream attributions and this Software's own. Shipping it discharges the
whole of this Section.

**This obligation survives whatever the build does to the code.** Shading, package relocation,
minification, obfuscation, ahead-of-time or native-image compilation and tree-shaking are all normal
engineering and none is prohibited, but none of them removes the requirement to ship `NOTICE`. If the
Software's classes are renamed, inlined, compiled to a native binary or reduced to the subset an
Application actually calls, the attribution still travels with the result.

This matters more than it may appear. The upstream licences require their notices in every
distribution, and a build step that quietly drops `META-INF` turns a routine packaging choice into a
breach of Google's, Foxit's, Adobe's and the FreeType Project's terms, which, as Section 3.4 records,
is not something a fee has ever bought relief from.

Failure to do so is a breach of the upstream licences independently of this Agreement, and is not
cured by having paid the fee.

**Mozilla Rhino.** The optional `jux-pdf-js` module contains files from Mozilla Rhino, which remain under
the Mozilla Public License 2.0. The Licensee's rights in those files come from that licence, not from
this Agreement. Nothing here restricts them, and `NOTICE` explains how to obtain their source.

The Licensor gives no warranty for, and accepts no liability arising from, any third-party component.

---

## 6. Ownership

The Software is licensed, not sold. The Licensor retains all right, title and interest in and to the
Software, including all intellectual property rights in it, subject to the upstream rights described
in Section 5.

The Licensee retains all right, title and interest in an Application, excluding the Software itself.

If the Licensee sends the Licensor suggestions, bug reports or other feedback, the Licensor may use it
for any purpose without obligation to the Licensee.

---

## 7. Support, maintenance and updates

Releases made available during a paid Subscription Period are included, as described in Section 1
("Covered Version").

Support and maintenance (response times, bug-fix commitments, or assistance of any kind) are **not**
included unless separately agreed in writing. The Licensor is under no obligation to make any
particular release, fix or feature available during a Subscription Period.

### 7.1 The Licensee's responsibility

**The Licensee alone decides how the Software is used, and is alone responsible for the result**, for
its Applications, and for everything its Applications do. In particular:

1. **Output must be checked.** PDF is a complex format, and real documents are often malformed. The
   Software may render, extract, convert, edit or write a document incorrectly, incompletely or
   differently from other software. The Licensee is responsible for testing the Software with its own
   documents and for verifying any output it relies on.
2. **Security and legal features are tools, not guarantees.** Redaction, encryption, digital signatures,
   signature validation, sanitisation and removal of hidden content, PDF/A and PDF/UA conformance,
   accessibility checks, OCR and format conversion are provided as tools. The Licensor does not
   guarantee that a document produced or checked with them is secure, fully redacted, legally valid,
   conformant, accessible or accurate. Where those results matter, the Licensee shall verify them
   independently before relying on them or representing them to anyone.
3. **Untrusted input.** The Licensee is responsible for deciding which documents its Applications open,
   for isolating them where that is prudent, and for any decision to enable document scripts.
4. **No high-risk use.** The Software is not designed, tested or intended for use where its failure
   could lead to death, personal injury, or severe physical, property or environmental damage,
   including medical devices, aviation, nuclear facilities, transport control or weapons systems. The
   Licensee shall not use it there.
5. **Content and compliance.** The Licensee is responsible for the documents it and its users process,
   for having the right to process them, and for complying with every law that applies to its
   Applications, including privacy, data protection, accessibility, records retention, export and
   electronic-signature laws.
6. **Its own customers.** The Licensee is responsible for its own customers and end users, including any
   promise it makes them about what an Application does.

---

## 8. Verification

Because the Software contains no enforcement mechanism (Section 2.1), the Licensor may, no more than
once in any twelve-month period and on thirty (30) days' written notice, ask the Licensee to confirm
in writing the number of Seats then in use and the Applications into which the Software has been
incorporated.

The Licensee shall respond within thirty (30) days. A written statement from an officer of the
Licensee is sufficient; the Licensor does not require access to the Licensee's systems, source code or
premises, and will not ask for build logs, commit histories or anything else that a Licensee operating
under security or data-protection constraints could not lawfully provide.

**The confirmation covers the whole relationship, not only the current year.** It shall state the
number of Seats in use in each Subscription Period to date. If it shows more Seats in use in any period
than were paid for, the Licensee shall pay the difference for every affected period at the standard
rate then applicable to that period, together with interest at the rate in Section 3.5(6) and the
Licensor's reasonable costs of the verification.

This is intended as compensation for what was not paid, not as a punishment, and should be read that
way.

**The confirmation is a representation.** The Licensee makes it knowing that the Licensor relies on it,
in place of the technical enforcement it chose not to build. A confirmation that is knowingly false is a
material breach that cannot be remedied.

**When good faith fails.** The written confirmation is the normal, and expected, means of verification.
The Licensor may go further only if the Licensee does not respond in time, or if the Licensor has
reasonable, documented grounds to believe a confirmation is materially inaccurate. In that case the
Licensor may appoint an independent accountant or auditor bound by confidentiality, at the Licensor's
cost, to verify the Seat count. The auditor works on records the Licensee can lawfully provide, during
business hours, on fifteen (15) days' notice, and reports only the Seat count and the Applications. If the
audit shows an underpayment of five per cent (5%) or more for any period, the Licensee shall also bear
the cost of the audit.

---

## 9. Termination

The Licensor may terminate this Agreement if the Licensee materially breaches it (including a breach
of Section 4 or Section 5, or non-payment) and fails to remedy the breach within thirty (30) days of
written notice. A breach incapable of remedy takes effect on notice. A breach of Section 4(0), 4(1)
or 4(5), or a knowingly false confirmation under Section 8, is incapable of remedy.

Termination does not release the Licensee from fees already due, from fees owed for unlicensed use, or
from any liability for breach or infringement that arose before it.

**Termination is not the same as letting a subscription lapse, and is deliberately harsher.** A lapse
is the ordinary end of a commercial relationship and costs the Licensee only its right to keep
developing (Section 3.3). Termination follows an uncured breach. On termination the Licensee shall
stop using the Software to develop, **and shall also stop distributing** the Software and any
Application containing it. Section 3.2(1) and 3.2(2) do not survive termination.

**Section 3.2(3) does survive, without qualification.** Every end user of an Application distributed
before termination keeps their rights in full, permanently. The Licensor's remedy is against the
Licensee, not against the Licensee's customers, who did nothing wrong, are not parties to this
Agreement, and cannot be expected to unpick it.

Sections 2.0, 3.2(3), 3.4, 3.5 (as to amounts owed), 5, 6, 7.1, 8 (for amounts
arising before termination), 10, 11, 11.1 and 12 survive termination, and so does Section 2.0's
obligation on the Licensee's own end-user terms.

---

## 10. Warranty disclaimer

THE SOFTWARE, ITS DOCUMENTATION, ANY SUPPORT AND ANY OTHER MATERIAL THE LICENSOR PROVIDES ARE PROVIDED
"AS IS" AND "AS AVAILABLE", WITH ALL FAULTS, AND WITHOUT WARRANTY OF ANY KIND, EXPRESS, IMPLIED OR
STATUTORY, INCLUDING ANY WARRANTY OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE, TITLE,
NON-INFRINGEMENT, ACCURACY, QUIET ENJOYMENT, OR ARISING FROM A COURSE OF DEALING OR USAGE OF TRADE.

The Licensor does not warrant that the Software is free of defects, that it will meet the Licensee's
requirements, that its output will be correct, secure, conformant or legally effective, or that its
operation will be uninterrupted or error-free. The entire risk as to the quality, performance and
results of the Software is with the Licensee.

No statement by the Licensor, in documentation, on a website, in support or in sales material, is a
warranty unless the Order expressly says it is one and is signed by the Licensor.

Nothing in this Section excludes liability that cannot lawfully be excluded.

---

## 11. Limitation of liability

TO THE MAXIMUM EXTENT PERMITTED BY APPLICABLE LAW, IN NO EVENT SHALL THE LICENSOR BE LIABLE FOR ANY
INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY OR CONSEQUENTIAL DAMAGES, OR FOR ANY LOSS OF PROFITS,
REVENUE, DATA, GOODWILL OR BUSINESS, ARISING OUT OF OR IN CONNECTION WITH THIS AGREEMENT OR THE USE OF
THE SOFTWARE, HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY.

THE LICENSOR'S TOTAL AGGREGATE LIABILITY UNDER OR IN CONNECTION WITH THIS AGREEMENT AND THE SOFTWARE,
FOR ALL CLAIMS TOGETHER, SHALL NOT EXCEED THE FEES ACTUALLY PAID BY THE LICENSEE IN THE TWELVE (12) MONTHS
PRECEDING THE EVENT GIVING RISE TO THE FIRST CLAIM.

These limits apply to the Licensor and to its owners, officers, employees and contractors, who may rely
on them. They apply even if a remedy fails of its essential purpose, and even if the Licensor was
advised of the possibility of the damage. They reflect an allocation of risk that the fees depend on.

These limits do not limit the Licensee's obligation to pay fees, its liability for breach of Section 4, its liability for infringing the Licensor's intellectual property, or its obligations under
Section 11.1.

Nothing in this Agreement excludes or limits liability which cannot lawfully be excluded or limited.

### 11.1 Indemnity by the Licensee

The Licensee shall defend, indemnify and hold harmless the Licensor and its owners, officers, employees
and contractors against any third-party claim, and any resulting loss, liability, damage, fine,
settlement, cost or expense, including reasonable legal fees, that arises from:

1. an Application, or any document created, processed or output by it;
2. the Licensee's or its end users' use of the Software;
3. any warranty, representation or commitment the Licensee makes to anyone about an Application or the
   Software;
4. the Licensee's breach of this Agreement, of an upstream licence named in `NOTICE`, or of any law; or
5. content, data or documents the Licensee or its end users supply.

The Licensor shall notify the Licensee of such a claim promptly, and may take part in its defence with
counsel of its own choosing at its own cost. The Licensee shall not settle any claim in a way that
admits fault on the Licensor's part or imposes an obligation on it without the Licensor's written
consent.

### 11.2 No indemnity by the Licensor

**The Licensor gives no indemnity of any kind**, including against claims that the Software infringes a
third party's intellectual property, unless an Order expressly provides one and is signed by the
Licensor. Any indemnity so provided is subject to Section 11.

---

## 12. General

**Entire agreement.** This Agreement, together with the applicable Order, is the entire agreement
between the parties concerning the Software, and supersedes all prior discussions. Terms on a
purchase order or other document issued by the Licensee do not apply.

**Severability.** If any provision is held unenforceable, the remainder continues in full force.

**No waiver.** A failure to enforce any provision is not a waiver of it.

**Insolvency.** The rights granted by this Agreement are personal to the Licensee and are granted on a
non-exclusive basis. They may not be sold, assigned or transferred by a receiver, trustee, administrator
or liquidator, or as part of a sale of assets in an insolvency or liquidation, without the Licensor's
written consent. To the extent permitted by applicable law, this Agreement terminates on the Licensee
entering liquidation or having a receiver or administrator appointed over the whole of its business.

The rights that survive under Section 3.2 belong to the original Licensee and to the end users of
Applications it distributed. They are not an asset severable from that business and may not be
acquired independently of it.

**Assignment and change of control.** The Licensee may not assign this Agreement without the Licensor's
prior written consent, except to a successor in interest of substantially all of its business, on
written notice given within thirty (30) days.

Where this Agreement passes to a successor by merger, acquisition or restructuring, **it passes as it
is**: the successor receives the Seat count stated in the Order and nothing more, and Section 1's
definition of "Licensee" continues to exclude that successor's own affiliates. Acquiring a Licensee
does not licence the acquirer's wider organisation, and the Licensor may require the verification
described in Section 8 on the change of control rather than waiting for the annual cycle.

**Selling an Application to someone else.** Where the Licensee sells, assigns or otherwise transfers an
Application containing the Software to another party (including to a parent, an affiliate or a
purchaser of that asset alone), the Licensee shall procure that the transferee either takes its own
licence from the Licensor or accepts this Agreement in respect of that Application, **before** the
transferee carries out any further development on it. Section 3.2 continues to protect end users of
copies already distributed, and this paragraph does not disturb them.

This is an obligation on the Licensee, because that is who this Agreement can bind. It is stated
because the position is otherwise easy to misread: a transferee acquires the copy, not a licence to
develop with it. A transferee without its own licence holds only the end-user right in Section 2.0, and
may not develop the Application further. Buying an asset does not strip the licence from the software
inside it, and no arrangement between the Licensee and a purchaser can grant rights neither of them
holds.

**Notices.** Notices under this Agreement shall be in writing and sent to the addresses in the Order.
Until an Order names another address, notices to the Licensor go to contact@xssit.com.

**Governing law.** This Agreement is governed by the laws of the **State of Florida, United States of
America**, without regard to its conflict-of-law provisions. The United Nations Convention on
Contracts for the International Sale of Goods does not apply.

**Venue.** The parties submit to the exclusive jurisdiction of the state and federal courts located in
the State of Florida for any dispute arising out of or relating to this Agreement, and each waives any
objection to that venue on grounds of inconvenient forum.

**Injunctions.** A breach of Section 4 or 5 would cause the Licensor harm that money alone cannot
repair. The Licensor may seek an injunction or other equitable relief, in any court of competent
jurisdiction, without posting a bond where the law allows, in addition to any other remedy.

**Jury waiver.** TO THE EXTENT PERMITTED BY LAW, EACH PARTY KNOWINGLY AND VOLUNTARILY WAIVES ANY RIGHT
TO A TRIAL BY JURY IN ANY ACTION ARISING OUT OF OR RELATING TO THIS AGREEMENT.

**Legal costs.** In any action to enforce this Agreement, the prevailing party is entitled to recover its
reasonable legal fees and costs.

**Time limit for claims.** To the extent permitted by law, any claim by the Licensee against the
Licensor must be brought within one (1) year after it arises, or it is barred.

**Force majeure.** The Licensor is not liable for any delay or failure caused by events beyond its
reasonable control.

**Relationship.** The parties are independent contractors. Nothing in this Agreement creates a
partnership, agency, joint venture or employment relationship.

**Third parties.** Except for the end users' rights in Sections 2.0 and 3.2(3), and the persons protected
by Sections 11 and 11.1, no one who is not a party has any right under this Agreement.

**Changes.** The Licensor may publish a new version of this Agreement. It applies from the Licensee's
next renewal, or earlier if the Licensee agrees. A Subscription Period already paid for stays under the
version in force when it began.

**Signatures and language.** An Order may be accepted electronically, and an electronic acceptance or
signature is as binding as a handwritten one. This Agreement is written in English. If it is
translated, the English version prevails.

**Summaries.** `LICENSE.md` and any other summary are for convenience only. Where a summary differs from
this Agreement, this Agreement prevails.

---

## Obtaining a licence

Commercial licences are issued by XTREME SOFTWARE SOLUTIONS.

| | Indie | Pro | Enterprise |
|---|---|---|---|
| Fee | per Seat, per year: **US$399** | per Seat, per year: **US$899** | per contract |
| Support | community | email | per contract, SLA available |

To obtain a licence, or for any question about this Agreement, write to **contact@xssit.com**.
