# jux-pdf: Contributor Licence Agreement

**Version 1.1**

Thank you for contributing to jux-pdf.

This agreement exists for one reason, and it is worth stating plainly rather than burying: **jux-pdf is
proprietary.** It is distributed in binary form, free to individuals under a Personal Licence and to
everyone else under a paid Commercial Licence, and its source is confidential. Doing that requires the
right to licence *all* of the code on those terms, including yours.

Without this agreement we could merge your contribution and then not be permitted to include it in a
release, because you would hold copyright in it and would not have licensed it to us on terms that allow
a proprietary release. That would quietly break the project's licensing model for every file your work
touched.

**You keep your copyright.** This is a licence, not an assignment. You may use, publish, sell and
relicense your own contribution anywhere else, for any purpose, with no obligation to us. Section 6
says so explicitly.

---

## 1. Definitions

**"Project"**: jux-pdf, and any of its modules and artifacts, maintained by XTREME SOFTWARE SOLUTIONS.

**"We"**, **"Us"**, **"Licensor"**: XTREME SOFTWARE SOLUTIONS.

**"You"**: the individual or legal entity agreeing to this document. If You are agreeing on behalf of
an entity, You confirm You are authorised to bind it.

**"Contribution"**: any original work of authorship, including any modification of or addition to an
existing work, that You intentionally submit to the Project for inclusion in it. "Submit" means any
form of communication sent to the Project or its maintainers (a pull request, a patch, a code block in
an issue, an email), excluding anything You clearly mark in writing as **"Not a Contribution"** at the
time You send it.

---

## 2. Copyright licence

You grant Us a **perpetual, worldwide, non-exclusive, royalty-free, irrevocable** licence in Your
Contribution to:

1. reproduce it, prepare derivative works of it, publicly display and perform it, and distribute it;
   and
2. **sublicense these rights, and licence the Contribution to third parties under any licence terms We
   choose (including proprietary, commercial terms) with or without source code.**

Point 2 is the operative clause. It is what allows Your Contribution to appear in a release under the
Personal and Commercial licences, and under any licence the Project adopts later. It does not permit Us
to change the licence of anything of Yours outside this Project.

## 3. Patent licence

You grant Us and to every recipient of the Project a **perpetual, worldwide, non-exclusive,
royalty-free, irrevocable** patent licence to make, have made, use, offer to sell, sell, import and
otherwise transfer the Project, limited to those patent claims You can license that are necessarily
infringed by Your Contribution alone or by the combination of Your Contribution with the Project.

If any entity brings patent litigation alleging that the Project or a Contribution within it
constitutes patent infringement, any patent licence granted under this section to that entity
terminates on the date the litigation is filed.

## 4. What You are telling Us

You represent that:

1. **The Contribution is Yours.** It is Your original creation, or You otherwise have the legal right
   to submit it under the terms of this agreement.
2. **Your employer is not a problem.** If Your employer has rights in work You create (through an
   employment contract, an assignment, or by operation of law), You have either obtained permission to
   make the Contribution on Your own behalf, or Your employer has signed the entity agreement in
   Section 8, or that employer has waived its rights.
3. **Third-party material is flagged.** If any part of Your Contribution is not Your original work, You
   will submit it separately and identify it clearly (its source, and the licence it comes under)
   so that We can decide whether it can be accepted. See Section 5, which matters more here than in
   most projects.
4. **You will tell us if this changes.** If any of the above becomes inaccurate, You will notify Us
   promptly.

## 5. Third-party code, and why this project is strict about it

jux-pdf is a **hand-written port of pdfium** and several other upstream projects, and its whole value
rests on that derivation being documented and honest. `NOTICE` records every upstream work, every
source file names the upstream file and the pinned commit it was ported from, and the build fails if
that record is broken.

Two consequences for You:

- **Do not paste code from any other project into a Contribution without saying so.** Not from Stack
  Overflow, not from another PDF library, not from an AI assistant that may have reproduced licensed
  code verbatim. If code came from somewhere, we need to know where, so it can be attributed or
  declined.
- **If You are porting from an upstream project we already track**, say which file and which commit.
  That is the ordinary way to contribute here and it is welcome; it just has to be recorded.

An unattributed copy is worse for this project than a missing feature. It puts the licensing of the
whole artifact in doubt, which is the one thing that cannot be fixed later.

## 6. What You keep

You retain all right, title and interest in Your Contribution. This agreement grants Us a licence; it
transfers nothing.

You are free to use, modify, publish, sell, relicense and otherwise exploit Your own Contribution
however You wish, including in other projects and under other licences, with no obligation to Us and
without needing Our permission. That freedom covers what You wrote. It does not cover the Project's
code around it, which Section 6.1 protects.

### 6.1 Confidentiality

The Project's source code is not public. Everything about the Project You receive or see in order to
contribute, other than Your own Contribution, is Our confidential information. That includes source
code, build scripts, tests, tools, the porting ledger, plans and unreleased features. You shall:

1. use it only to make Contributions to the Project;
2. not disclose, publish or share it with anyone, in whole or in part, including by pasting it into an
   online service, public repository or AI tool that retains or trains on what it receives; and
3. on Our request, or when You stop contributing, delete or return every copy You hold.

These obligations survive for as long as the information remains confidential. They do not cover
information that is or becomes public through no fault of Yours, or that You already lawfully had
without a duty of confidence.

### 6.2 Moral rights and attribution

To the extent the law allows, You waive, and agree not to assert, any moral right in Your Contribution
against Us or anyone licensed by Us, including the right to be named as author and the right to object
to modification. We may, but are not required to, credit You.

## 7. No obligations

You provide Your Contribution **"as is"**, without warranty of any kind, express or implied. You are
not required to provide support for it.

We are under no obligation to accept, merge, use or keep any Contribution, and may remove or replace it
at any time.

---

## 8. If You are contributing on behalf of an entity

Where Contributions are made by employees or contractors of a company in the course of their work, the
company should agree to this document as well, so that its rights are covered rather than assumed. In
that case:

- The company agrees to Sections 2 through 7 in respect of every Contribution made by its personnel.
- The company should keep a current list of the individuals authorised to contribute on its behalf and
  notify Us of changes.

An individual's agreement does not bind their employer, and an employer's agreement does not remove the
individual's own representation in Section 4.

---

## 9. General

**Governing law.** This agreement is governed by the laws of the State of Florida, United States of
America, without regard to its conflict-of-law provisions.

**Paid work is different.** This agreement is for people who contribute by invitation. Anyone We pay to
write code for the Project, as an employee, contractor or agency, should sign a written agreement that
assigns the copyright in that work to Us. Where such an agreement exists, it prevails over this one.

**Injunctions.** A breach of Section 6.1 would cause Us harm that money alone cannot repair. We may seek
an injunction in any court of competent jurisdiction, in addition to any other remedy.

**Entire agreement.** This is the whole of the agreement between us concerning Contributions.

**Severability.** If any provision is unenforceable, the rest continues in force.

---

## How to agree

State the following in Your first pull request, or email it to contact@xssit.com:

```
I have read the jux-pdf Contributor Licence Agreement (CLA.md) and I agree to it
for this and all future contributions I make to jux-pdf.

Name:
GitHub username:
Email:
Entity (if contributing on behalf of a company, and see Section 8):
Date:
```

One agreement covers all Your future contributions. You do not need to repeat it per pull request.
