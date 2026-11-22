# SENG 403 · Lab 6 — Integration and API testing

In this lab you write integration tests. In Part A your tests talk to a real Juice Shop over HTTP (API tests). In Part B you test three modules of a small shop together, you write a stub, and you make a weak mock test strong.

## The story

You work for the company that makes the JuiceBar online shop. Three developers wrote three modules: `basket` (the weight of a basket), `courier` (the delivery price from the courier company) and `checkout` (the delivery fee; it uses the other two). Each developer wrote unit tests, and all tests pass. In the checkout tests the courier is a mock. Nobody has tested the three modules together. The shop also uses the Juice Shop API.

Your manager asks: "Please write integration tests: for the API, and for our three modules together." The worksheet tells you each step.

## Open the worksheet

- Worksheet: https://gokcer.github.io/SENG403_Lab6/SENG403_Lab6_Worksheet.html
- Cheatsheet: https://gokcer.github.io/SENG403_Lab6/SENG403_Lab6_Cheatsheet.html

Open the worksheet in your own browser and write your answers there. Your browser saves your answers. Use the same browser on the same computer until you finish. At the end, click **Download my answers**.

**The expected result of every test comes from a rule in the worksheet, never from what the program returns.**

## Start the lab in GitHub Codespaces (recommended)

You do not need to install anything on your computer.

1. Sign in to GitHub.
2. Click the **Fork** button at the top of this page. Then click **Create fork**. Now you have your own copy of the lab.
3. In **your fork**, click the green **Code** button. Open the **Codespaces** tab and click **Create codespace on main**.
4. Wait a few minutes. The first start downloads two containers: one for your code (Python, Java, Maven, VS Code extensions) and one with **Juice Shop**. When the terminal says `Lab 6 is ready`, you can start.
5. Open the worksheet and the cheatsheet from the links at the top of this page.

**Juice Shop in your browser:** open the **Ports** tab (next to the Terminal). Port **3000 (Juice Shop)** has a globe icon: click it. This Juice Shop is only yours. Your tests can change its data; nobody else sees it.

**Save your work often.** Commit and push it to your fork: open the **Source Control** view on the left, write a short message, click **Commit**, then **Sync Changes**.

A codespace uses your free monthly Codespaces hours. When you finish, stop it: click **Codespaces** in the bottom-left corner and choose **Stop Current Codespace**.

## Choose one track

You work in Python **or** in Java. Choose one track at the top of the worksheet.

### Python track

In the main folder of the lab:

```bash
pytest -v
```

The output ends with `8 passed`. This is the setup step. Run only one file:

```bash
pytest -v test_api.py
```

You can also run the tests from the **Testing** view (the flask icon on the left).

### Java track

```bash
cd java
```

```bash
mvn -q test
```

No output means all tests passed. The results are in `target/surefire-reports`.

### Juice Shop somewhere else

The API tests use the address in the environment variable `JUICE_URL` (default `http://localhost:3000`). If your teacher says so, you can use another Juice Shop, for example:

```bash
JUICE_URL=https://juice.armikom.com pytest -v test_api.py
```

## Work on your own computer (optional)

Clone your fork. Start Juice Shop with Docker: `docker run --rm -p 3000:3000 bkimminich/juice-shop:v20.3.0`. Python track: Python 3.10 or newer, then `pip install -r requirements.txt`. Java track: JDK 17 or newer and Maven (the first run downloads JUnit, REST Assured and Mockito).

## The files

| File | What it is |
|---|---|
| `basket.py`, `courier.py`, `checkout.py` | The three modules of the shop (Python). The rules are at the top of each file |
| `test_basket.py`, `test_courier.py`, `test_checkout.py` | The unit tests of the three teams |
| `test_api.py` | API tests against Juice Shop. You add your Part A tests here |
| `conftest.py` | Helpers (fixtures) for the API tests: `juice_url`, `new_customer` |
| `java/` | The same in Java: `src/main/java/juicebar/` (code), `src/test/java/juicebar/` (tests, `JuiceShop.java` helper) |
| `SENG403_Lab6_Worksheet.html` | The worksheet |
| `SENG403_Lab6_Cheatsheet.html` / `.pdf` | Words, commands and examples |
| `.devcontainer/` | The Codespaces setup (two containers: lab + Juice Shop) |

## Hand in

1. the file that you get with the **Download my answers** button,
2. your test files (`test_api.py`, `test_integration.py`, `test_checkout.py` or the Java files),
3. your corrected `checkout.py` (or `Checkout.java`).

**Ethics:** send changed requests only to your own Juice Shop or the class Juice Shop, never to a real website.
