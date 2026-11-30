# Lab 13 Evidence

## Little's Law Ceiling (Platform Threads)
- Tomcat max threads: `20`
- Delay: `350 ms` (`0.35 s`)
- Theoretical ceiling: `20 / 0.35 = 57.14 req/s` (at concurrency `200`)

## Benchmark Results (`oha -n 2000 -c 200` after warm-up `oha -n 500 -c 50`)
| Configuration | Concurrency | req/s | p50, ms | p99, ms | Errors |
| --- | --- | --- | --- | --- | --- |
| MVC, platform threads (pool of 20) | 200 |  |  |  |  |
| MVC, virtual threads | 200 |  |  |  |  |
| WebFlux, Mono.delay | 200 |  |  |  |  |
| WebFlux, Thread.sleep on the event loop | 200 |  |  |  |  |
| WebFlux, sleep on boundedElastic | 200 |  |  |  |  |

## Explanation & Observations
1. ...
2. ...
3. ...
4. ...
5. ...
