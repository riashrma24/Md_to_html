# Md_to_html
This project is a real time markdown to html converter, that lets users to input their markdown text and preview its html in live time. It also allows users to switch from light theme to dark theme.

The frontend of this project is built using React, and the backend is built via Java. External libraries are not used for backend code, thus even the low level network details are implemented from scratch. 

## Whats the use of this project ?

Markdown is widely used because it is easier to write than HTML, human-readable, supported by platforms like GitHub, blogs, documentation tools, and CMS systems
However, browsers do not render Markdown directly. This project solves that problem by:

1. Taking Markdown as input
2. Parsing it on the backend
3. Converting it to valid HTML
4. Sending HTML back for live preview

This mimics how real-world editors (GitHub, Medium, Notion) work internally.

## Implementation steps : 

Step 1: Backend HTTP Server (Java)

Used com.sun.net.httpserver.HttpServer

Created a /convert POST endpoint

Handled raw HTTP requests manually (no frameworks)

This helps understand how servers actually work under the hood.

Step 2: Markdown Processing Pipeline

The backend processes Markdown in three stages:

Lexing

Parsing

Rendering

This is inspired by how compilers and interpreters work.

Step 3: Lexer (Tokenization)

Markdown input is converted into tokens like:

HASH        -> #
DOUBLE_HASH -> ##
STAR        -> *
DOUBLE_STAR -> **
TEXT        -> normal text
NEWLINE     -> \n
EOF         -> end of file


This allows structured processing instead of raw string replacements.

Step 4: Parser (AST Creation)

The parser converts tokens into an Abstract Syntax Tree (AST):

HeadingNode

ParagraphNode

Each node represents a meaningful Markdown construct.

Step 5: HTML Renderer

AST nodes are converted to HTML:

<h1>Heading</h1>
<p>This is <strong>bold</strong></p>


Inline formatting (*italic*, **bold**) is handled separately.

Step 6: Frontend (React + Vite)

Frontend responsibilities:

Markdown editor (textarea)

Live preview panel

Dark / Light mode toggle

API communication with backend

Step 7: Frontend–Backend Integration

Frontend sends Markdown via fetch()

Backend returns rendered HTML

HTML is injected using dangerouslySetInnerHTML

<img width="677" height="794" alt="image" src="https://github.com/user-attachments/assets/3f2bbde5-09cb-4612-92ee-128604c2a8fb" />

