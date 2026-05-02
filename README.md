# LLD: Ride-Sharing App (like Uber)

Driver matching, trip lifecycle, dynamic fare calculation with surge pricing.

## Key Classes
| Class | Responsibility |
|-------|---------------|
| `RideService` | Matches nearest driver, manages trips |
| `Trip` | Full lifecycle: request → assign → start → complete |
| `Driver` / `Rider` | User profiles with location tracking |
| `FareStrategy` | Interface for pluggable pricing |
| `StandardFare` | baseFare + perKm × dist + perMin × time |
| `SurgeFare` | Decorator wrapping any strategy with surge multiplier |
| `Location` | GPS coordinates with Haversine-based distance |

## Design Patterns
- **Strategy** — `FareStrategy` swaps pricing models
- **Decorator** — `SurgeFare` wraps `StandardFare`

## Fare Rates
| Category | Base | /km | /min |
|----------|------|-----|------|
| AUTO | Rs 20 | 8 | 1 |
| MINI | Rs 30 | 10 | 1.5 |
| SEDAN | Rs 50 | 14 | 2 |
| SUV | Rs 80 | 18 | 2.5 |
| PREMIUM | Rs 120 | 25 | 3 |

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.lld.ridesharing.Main
```
