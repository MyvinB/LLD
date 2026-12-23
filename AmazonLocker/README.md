# Amazon Locker (LLD)

Self-service parcel locker low-level design implementation in Java. A driver deposits a parcel and gets a code; the customer uses that code to pick it up.

## Reference
- [Hello Interview — Amazon Locker Problem Breakdown](https://www.hellointerview.com/learn/low-level-design/problem-breakdowns/amazon-locker)

## Requirements
1. A locker has a fixed set of compartments, each small, medium or large.
2. Depositing a parcel assigns a free compartment of the exact same size and returns a code.
3. If no compartment of that size is free, the deposit is rejected.
4. The code alone is enough to pick up the parcel, and it works only once.
5. Codes expire after 7 days. Wrong and expired codes give different errors.
6. An expired parcel keeps its compartment occupied until staff collect it.

Out of scope: sending the code to the customer, delivery logistics, payments, UI, multiple locker stations, concurrent access.

## Classes
- `AmazonLocker` — entry point; `main` runs checks for every flow
- `Locker` — public API: deposit, pickup and collecting expired parcels
- `AccessToken` — a code, its expiry time and the compartment it opens
- `Compartment` — one physical slot: its size, state and parcel
- `Parcel` — size and content
- `Driver` — not used by the current design
- `Size` — `SMALL`, `MEDIUM`, `LARGE`
- `State` — `FREE`, `OCCUPIED`

## API
| Method | Result |
|---|---|
| `addPackage(Parcel)` | Returns the code, or throws if no compartment of that size is free |
| `getParcel(String code)` | Returns the parcel and frees the compartment, or throws if the code is wrong or expired |
| `getExpiredParcel()` | Returns all expired parcels, frees their compartments and removes their codes |

## Design decisions
- **A map from code to `AccessToken`** finds the compartment directly, so the code carries no meaning.
- **Occupancy is stored on the compartment**, not worked out from codes, because a parcel can still be inside after its code expires.
- **Expiry belongs to `AccessToken`**, which keeps the code's rules separate from the physical compartment.
- **Codes are removed after pickup**, so an old code cannot open the next customer's compartment.

## Known gaps
- A new code is not checked against active codes, so a rare duplicate would overwrite one.
- Errors are plain `RuntimeException`s rather than specific types.
- Codes use `Random`; `SecureRandom` would be harder to predict.

## Possible extensions
- Use a larger compartment when the exact size is full
- Mark compartments as out of service
- Reserve a compartment first, then confirm the deposit

## Run
From the repository root:
```
javac -d out AmazonLocker/*.java
java -cp out AmazonLocker.AmazonLocker
```
