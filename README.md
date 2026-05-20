# Itinerary Prettifier

A command-line tool that converts raw, administrator-formatted flight itineraries into customer-friendly text.

The tool processes airport codes, dates, times, and whitespace, producing a clean and readable itinerary file.

## Project Overview

Airline booking systems often generate text itineraries that are difficult for customers to read.

Itinerary Prettifier solves this by:

Converting airport codes into airport names or city names

Formatting ISO-8601 dates and times into human-friendly formats

Normalizing whitespace

Validating airport lookup data at runtime

Optionally highlighting important information in the terminal

The program is designed to meet all mandatory requirements and includes several optional enhancements.

## Requirements

Java 11 or later

Command-line environment

No external libraries are required.

## Project Structure
```
itinerary-prettifier/
├── src/
│   ├── Prettifier.java
│   ├── ItineraryProcessor.java
│   ├── AirportLookup.java
│   ├── Airport.java
│   ├── LookupMalformedException.java
│   ├── DateTimeFormatterUtil.java
│   ├── WhitespaceNormalizer.java
│   ├── ColorFormatter.java          
│   └── Ansi.java                    
├── build/                            (compiled classes)
├── input.txt                         (example input)
├── output.txt                        (generated output)
├── airport-lookup.csv
└── README.md
```

## Build Instructions

From the project root:

Create `input.txt` file

Compile:

```bash
javac -d build src/*.java
```


## Usage

### Standard usage:

```bash
java -cp build Prettifier input.txt output.txt airport-lookup.csv
```

Reads the itinerary from input.txt

Writes the processed itinerary to output.txt

Uses the airport lookup CSV at runtime

The program produces no console output on success.


### Display usage help:

```bash
java -cp build Prettifier -h
```

Output:
```
itinerary usage:
$ java Prettifier.java ./input.txt ./output.txt ./airport-lookup.csv
```

## Airport Code Conversion

Supported codes:
```
Format	Meaning
#LAX	IATA airport code
##EGLL	ICAO airport code
*#LHR	City name (IATA)
*##EDDF	City name (ICAO)
```

### Example

Input:

```text
Your flight departs from *#LHR and arrives at ##EDDM.
```

Output:

```text
Your flight departs from London and arrives at Munich Airport.
```


Airport and city data are loaded dynamically from the CSV file.

No airport data is hard-coded.

### Airport codes are case-insensitive:

```
#lhr, ##eddm, *#fra
```


## Date and Time Formatting

ISO-8601 date-time expressions are converted as follows:
```
Input	                        Output
D(2022-05-09T08:07Z)	        09 May 2022
T12(2069-04-24T19:18-02:00)	    07:18PM (-02:00)
T24(2032-07-17T04:08+13:00)	    04:08 (+13:00)
Z offset	                    Displayed as (+00:00)
```

Malformed date or time expressions are left unchanged.

### Example

Input:

```
1. D(2022-05-09T08:07Z)
2. T12(2069-04-24T19:18-02:00)
3. T12(2080-05-04T14:54Z)
4. T12(1980-02-17T03:30+11:00)
5. T12(2029-09-04T03:09Z)
6. T24(2032-07-17T04:08+13:00)
7. T24(2084-04-13T17:54Z)
8. T24(2024-07-23T15:29-11:00)
9. T24(2042-09-01T21:43Z)
```

Output:

```
1. 09 May 2022
2. 07:18PM (-02:00)
3. 02:54PM (+00:00)
4. 03:30AM (+11:00)
5. 03:09AM (+00:00)
6. 04:08 (+13:00)
7. 17:54 (+00:00)
8. 15:29 (-11:00)
9. 21:43 (+00:00)
```


## Whitespace Normalization

Vertical whitespace (\v, \f, \r) is converted to \n

No more than one blank line is allowed consecutively


## Error Handling
```
Condition	                Message
Wrong argument count	    Usage displayed
Input file missing	        Input not found
Airport lookup missing	    Airport lookup not found
Malformed airport lookup	Airport lookup malformed
```

In all error cases, the output file is not created or overwritten.


## Optional Bonus: Colorized Output (--color)

When the --color flag is provided, the program prints a formatted version of the itinerary to stdout.
The output file remains plain text.

Command:

```bash
java -cp build Prettifier input.txt output.txt airport-lookup.csv --color
```

### Color Scheme
```
Element	                        Color
Dates	                        Blue
Times	                        Yellow
Positive timezone offsets	    Green
Negative timezone offsets	    Red
```

This feature is optional and does not affect default behavior.


## CSV Requirements

First row must be a header

Required columns:
```
name
iso_country
municipality
icao_code
iata_code
coordinates
```
Column order may vary

Any missing or blank column causes the lookup to be considered malformed.

## Composer

Tõnis Kaska