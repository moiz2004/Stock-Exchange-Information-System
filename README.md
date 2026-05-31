# Stock-Exchange-Information-System
The program connects to the Financial Modeling Prep (FMP) API to retrieve real-time financial data
## Overview

SXME (Stock Exchange Management Environment) is a Java Swing-based desktop application that provides financial market insights by retrieving and displaying company financial data and market news.

The application integrates with the Financial Modeling Prep (FMP) API to fetch real-time financial information, including:

- Income Statements
- Balance Sheets
- Cash Flow Statements
- Financial News
- Company Market Data

The system presents this information through an interactive graphical user interface built using Java Swing.

---

## Features

### Financial Statement Analysis
- View company Income Statements
- Analyze Balance Sheets
- Review Cash Flow Statements
- Search companies using stock ticker symbols

### Market News
- General financial news
- Press release news
- Stock-related news updates

### Dashboard
- Centralized navigation panel
- Quick access to financial reports
- User-friendly interface

### Data Storage
- JSON-based data persistence
- Local storage of fetched financial data
- Cached company information

---

## Technology Stack

| Technology | Purpose |
|------------|----------|
| Java | Core Application Development |
| Java Swing | GUI Development |
| Financial Modeling Prep API | Financial Data Source |
| JSON | Data Storage Format |
| NetBeans | IDE & Project Management |

---

## Project Structure

```
Stock_Exchange/
│
├── src/
│   ├── Main.java
│   ├── Login.java
│   ├── Dashboard.java
│   ├── FmpApiFetcher.java
│   ├── FmpParser.java
│   ├── JsonFileManager.java
│   ├── MarketData.java
│   │
│   ├── IncomeStatement.java
│   ├── IncomeUI.java
│   │
│   ├── BalanceSheet.java
│   ├── BalanceSheetUI.java
│   │
│   ├── CashFlow.java
│   ├── CashFlowUI.java
│   │
│   └── NewsUI.java
│
├── build/
├── dist/
└── nbproject/
```

---

## How It Works

### 1. User Login
The application starts with the login screen.

### 2. Dashboard Access
After authentication, users are redirected to the main dashboard where they can:

- Search companies
- View financial statements
- Access news feeds

### 3. Data Retrieval
The application communicates with the Financial Modeling Prep API using:

```java
https://financialmodelingprep.com/stable
```

### 4. Data Processing
Retrieved JSON data is:
- Parsed
- Converted into Java objects
- Stored locally
- Displayed in Swing tables and forms

---

## API Integration

The application uses Financial Modeling Prep (FMP) endpoints:

### Income Statement
```
/income-statement
```

### Balance Sheet
```
/balance-sheet-statement
```

### Cash Flow
```
/cash-flow-statement
```

### General News
```
/news/general-latest
```

### Press Releases
```
/news/press-releases-latest
```

### Stock News
```
/news/stock-releases-latest
```

---

## Installation

### Prerequisites

- Java JDK 8 or higher
- NetBeans IDE (recommended)
- Internet connection
- Financial Modeling Prep API Key

### Steps

1. Clone the repository:

```bash
git clone https://github.com/moiz2004/Stock-Exchange-Information-System
.git
```

2. Open the project in NetBeans.

3. Configure your API key in:

```java
FmpApiFetcher.java
```

Replace:

```java
private final String apiKey = "USE_YOUR_OWN_API_KEY";
```

4. Build the project.

5. Run:

```bash
Main.java
```

---

## Sample Supported Companies

The application is configured to work with symbols such as:

- AAPL
- MSFT
- TSLA
- NVDA
- GOOG
- AMZN
- WMT
- META
- JPM
- AMD

Additional symbols can be added easily.

---

## Future Improvements

- Portfolio Management
- Stock Price Charts
- Real-Time Market Updates
- Technical Indicators
- AI-Based Market Sentiment Analysis
- User Registration & Authentication Database
- Export Reports to PDF/Excel
- Watchlist Feature

---

## Security Note

For production deployment:

- Do not hardcode API keys.
- Store credentials in environment variables or configuration files.
- Implement encrypted user authentication.

---

## Authors

Developed as a Financial Market Analysis and Stock Exchange Information System using Java Swing and Financial Modeling Prep API.

---

## License

This project is intended for educational and academic purposes.
