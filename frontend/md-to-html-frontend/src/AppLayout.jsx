import React, { useState } from "react";
import Header from "./components/Header";
import Editor from "./components/Editor";
import Preview from "./components/Preview";
import "./App.css";

export default function AppLayout() {
  const [markdown, setMarkdown] = useState("");
  const [html, setHtml] = useState("");
  const [darkMode, setDarkMode] = useState(false);

  const convertMarkdown = async (value) => {
    setMarkdown(value);
    try {
      const res = await fetch("http://localhost:8082/convert", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ markdown: value }),
      });
      const text = await res.text();
      setHtml(text);
    } catch (err) {
      console.error("Fetch error:", err);
    }
  };

  return (
    <div className={`main-container ${darkMode ? "dark" : ""}`}>
      <Header
        darkMode={darkMode}
        toggleDarkMode={() => setDarkMode(!darkMode)}
      />
      <div className={`container ${darkMode ? "dark" : ""}`}>
        <Editor markdown={markdown} onChange={convertMarkdown} />
        <Preview html={html} />
      </div>
    </div>
  );
}
