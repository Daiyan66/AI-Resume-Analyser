# Phase 1: hiring workflow verification

This change affects the connected workspace, not the sample preview. Use local demo accounts and a disposable database or back up your local data before applying migration V16. Do not clear Docker volumes to test these changes.

## Start on Windows (PowerShell)

```powershell
git status --short
git fetch origin
git switch --track origin/fix/phase-1-hiring-workflow
docker compose up -d --build
docker compose ps
```

If the branch already exists locally, switch to it and pull with `git pull --ff-only`. If Git reports uncommitted work, keep or save those changes first; do not force the switch. Open [the connected dashboard](http://localhost:5174/dashboard) and [Mailpit](http://localhost:8025). Use separate normal/private windows for the recruiter and candidate.

## Required assessment (default)

1. As recruiter, create a job, add review criteria, leave **Assessment before interview** at **Required**, and publish.
2. As candidate, apply. Open the application’s progress link before any invitation: it should show **Waiting for recruiter review**, not a missing-page error.
3. As recruiter, open **Applications → Proceed to assessment**. Create/publish a template if needed and assign it with an opening and closing time. The candidate should receive the update and see the assessment card.
4. Try moving to an interview before the assessment passes: it must be rejected. Open the assessment within the scheduled window, submit as candidate and mark it **Passed** as recruiter.
5. Offer interview times in **Assessment & Interview → Interviews**. As candidate, choose a time. As recruiter, complete the interview after it starts, move the application to Interview if not already there, and record a human review for each criterion. The Offer action must be unavailable until the interview is complete and the rubric has reviews. Move to Offer and then record the hire.

## Direct interview (explicit per job)

1. Create another job and select **Optional (direct interview allowed)** before publishing.
2. After a different candidate applies, open the application and select **Open interview scheduling**. Offer times without assigning an assessment.
3. As candidate, check that the application appears under **Assessment & Interview**, open it, and select a slot. A different candidate must not be able to open that application’s private progress page.
4. If an assessment is assigned to an optional job instead, it still has to pass before an interview.

## Early decline and final decisions

- Before sending an assessment or interview invitation, use **Decline before invitation** and enter a private reason. Check that the candidate sees **Not selected** but not the private reason. The existing same-job cooldown still applies.
- After inviting, early decline is no longer available. Use **Structured review and decision**. A formal decision requires a human review for each criterion.
- Withdraw or decline an application with a pending interview offer and check it can no longer be booked. Existing interview commitments from before the migration can continue without retroactively assigning an assessment.

Phase 2 roles/notifications, Phase 3 workflow features, and Phase 4 AI changes are outside this PR.
