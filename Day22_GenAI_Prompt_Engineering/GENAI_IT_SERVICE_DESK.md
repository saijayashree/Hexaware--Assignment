# Introduction to Generative AI – Set 1: IT Service Desk Team

## Task 1 – Classify the eight activities

| Activity | Suitable? | Reason |
|---|---|---|
| Summarising an incident ticket | Suitable, with review | GenAI can turn long notes into a short summary. An engineer must check that the issue, impact and timeline are correct. |
| Drafting release notes | Suitable, with review | It can create a first draft from approved change details. The release owner must verify every change and known issue. |
| Deciding who receives a production access grant | Unsuitable for autonomous decision | Access is security-sensitive. Approval must follow the organisation's access policy and be made by an authorised human. |
| Explaining an unfamiliar error message | Suitable, with verification | It can explain likely meanings and suggest investigation steps. The engineer must check suggestions against logs and official documentation. |
| Approving a code change without review | Unsuitable | Generated output can contain bugs or security issues. Code must go through the normal review, test and approval process. |
| Generating test-case ideas | Suitable, with review | It can suggest normal, boundary and negative test ideas. The tester must check coverage and expected results. |
| Pasting customer data to get a faster answer | Unsuitable unless explicitly approved and protected | Customer data may be confidential or personal. Use only approved tools and remove or mask sensitive data according to policy. |
| Drafting user documentation | Suitable, with review | It can prepare a first draft. A product owner or engineer must verify steps, screenshots and version-specific details. |

## Task 2 – Three suitable use cases: benefit, risk and human check

### 1. Summarising an incident ticket
- **Benefit:** Engineers can understand the problem, impact and actions already taken more quickly.
- **Risk:** The summary may omit an important event or invent a detail.
- **Human check:** Compare the summary with the original ticket, logs and timeline before sharing it.

### 2. Drafting release notes
- **Benefit:** Saves time when preparing a clear first draft for users.
- **Risk:** The draft may describe a feature that was not released or omit a known issue.
- **Human check:** Compare every statement with the approved change list and release record.

### 3. Generating test-case ideas
- **Benefit:** Helps testers think of positive, negative and boundary scenarios.
- **Risk:** Suggested tests may not match the actual requirements.
- **Human check:** Review each test against the requirement and add missing business-specific cases.

## Task 3 – Three unsuitable use cases and their risks

### 1. Deciding production access grants
This should not be delegated to GenAI. The model may not know the complete access policy, the person's job responsibilities or the approval chain. A wrong recommendation can expose production systems or customer information. The decision also has accountability requirements: an authorised person must approve access and the decision must be auditable.

### 2. Approving code changes without review
GenAI cannot take responsibility for the quality or safety of a production change. It may miss a security weakness, a performance problem or an effect on another module. If the change is deployed without review and testing, the organisation may face an outage or data loss. Human code review and automated checks remain necessary.

### 3. Pasting customer data into an unapproved tool
Customer information may contain personal, confidential or regulated data. Sending it to an unapproved tool can create a privacy and compliance risk. Engineers should use approved tools, remove identifying details where possible and follow the organisation's data-handling rules. A faster answer does not justify exposing customer data.

## Task 4 – Traditional AI vs Generative AI

Traditional AI is commonly designed to classify, predict or make a decision from input data. For example, a support system may classify a ticket as a network issue or a payment issue.

Generative AI creates new content based on a prompt and patterns learned during training. For example, it can draft a short incident summary or a first version of release notes.

Both can make mistakes. Their outputs should be checked before they are used for important work.
